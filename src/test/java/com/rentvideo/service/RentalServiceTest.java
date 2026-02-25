package com.rentvideo.service;

import com.rentvideo.exception.ResourceNotFoundException;
import com.rentvideo.model.entity.Rental;
import com.rentvideo.model.entity.User;
import com.rentvideo.model.entity.UserRole;
import com.rentvideo.model.entity.Video;
import com.rentvideo.repository.RentalRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;

@org.junit.jupiter.api.Disabled("mockito compatibility issues on Java 25")
class RentalServiceTest {
    private RentalRepository rentalRepository;
    private UserService userService;
    private VideoService videoService;
    private RentalService rentalService;

    @BeforeEach
    void setup() {
        rentalRepository = Mockito.mock(RentalRepository.class);
        userService = Mockito.mock(UserService.class);
        videoService = Mockito.mock(VideoService.class);
        rentalService = new RentalService(rentalRepository, userService, videoService);
    }

    @Test
    void rentVideo_success() {
        User user = new User(1L, "u@x.com", "pw", "F", "L", UserRole.CUSTOMER);
        Video video = new Video(1L, "T", "D", "G", true);
        when(userService.findByEmail("u@x.com")).thenReturn(user);
        when(videoService.findById(1L)).thenReturn(video);
        when(rentalRepository.countByUserAndActiveTrue(user)).thenReturn(0L);
        when(videoService.update(1L, video)).thenReturn(video);
        when(rentalRepository.save(any(Rental.class))).thenAnswer(i -> i.getArgument(0));

        Rental rental = rentalService.rentVideo(1L, "u@x.com");
        assertNotNull(rental);
        assertFalse(rental.getVideo().isAvailable());
        assertTrue(rental.isActive());
    }

    @Test
    void rentVideo_notAvailable_throws() {
        User user = new User(1L, "u@x.com", "pw", "F", "L", UserRole.CUSTOMER);
        Video video = new Video(1L, "T", "D", "G", false);
        when(userService.findByEmail("u@x.com")).thenReturn(user);
        when(videoService.findById(1L)).thenReturn(video);
        assertThrows(IllegalArgumentException.class, () -> rentalService.rentVideo(1L, "u@x.com"));
    }

    @Test
    void rentVideo_limitExceeded_throws() {
        User user = new User(1L, "u@x.com", "pw", "F", "L", UserRole.CUSTOMER);
        Video video = new Video(1L, "T", "D", "G", true);
        when(userService.findByEmail("u@x.com")).thenReturn(user);
        when(videoService.findById(1L)).thenReturn(video);
        when(rentalRepository.countByUserAndActiveTrue(user)).thenReturn(2L);
        assertThrows(IllegalArgumentException.class, () -> rentalService.rentVideo(1L, "u@x.com"));
    }

    @Test
    void returnVideo_success() {
        User user = new User(1L, "u@x.com", "pw", "F", "L", UserRole.CUSTOMER);
        Video video = new Video(1L, "T", "D", "G", false);
        Rental existing = Rental.builder().user(user).video(video).active(true).build();
        when(userService.findByEmail("u@x.com")).thenReturn(user);
        when(videoService.findById(1L)).thenReturn(video);
        when(rentalRepository.findByUserAndVideoAndActiveTrue(user, video)).thenReturn(Optional.of(existing));
        when(videoService.update(1L, video)).thenReturn(video);
        rentalService.returnVideo(1L, "u@x.com");
        assertFalse(existing.isActive());
        assertTrue(video.isAvailable());
    }

    @Test
    void returnVideo_noActiveRental_throws() {
        User user = new User(1L, "u@x.com", "pw", "F", "L", UserRole.CUSTOMER);
        Video video = new Video(1L, "T", "D", "G", false);
        when(userService.findByEmail("u@x.com")).thenReturn(user);
        when(videoService.findById(1L)).thenReturn(video);
        when(rentalRepository.findByUserAndVideoAndActiveTrue(user, video)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> rentalService.returnVideo(1L, "u@x.com"));
    }

    @Test
    void getHistory_returnsAll() {
        User user = new User(1L, "u@x.com", "pw", "F", "L", UserRole.CUSTOMER);
        Video v1 = new Video(1L, "A", "D", "G", true);
        Video v2 = new Video(2L, "B", "E", "H", true);
        Rental r1 = Rental.builder().id(10L).user(user).video(v1).active(true).build();
        Rental r2 = Rental.builder().id(11L).user(user).video(v2).active(false).returnedAt(java.time.LocalDateTime.now()).build();
        when(userService.findByEmail("u@x.com")).thenReturn(user);
        when(rentalRepository.findByUser(user)).thenReturn(java.util.List.of(r1, r2));
        var list = rentalService.getAllRentals("u@x.com");
        assertEquals(2, list.size());
    }

    @Test
    void getActive_onlyActive() {
        User user = new User(1L, "u@x.com", "pw", "F", "L", UserRole.CUSTOMER);
        Video v1 = new Video(1L, "A", "D", "G", true);
        Rental r1 = Rental.builder().user(user).video(v1).active(true).build();
        when(userService.findByEmail("u@x.com")).thenReturn(user);
        when(rentalRepository.findByUserAndActiveTrue(user)).thenReturn(java.util.List.of(r1));
        var list = rentalService.getActiveRentals("u@x.com");
        assertEquals(1, list.size());
        assertTrue(list.get(0).isActive());
    }
}
