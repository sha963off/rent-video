package com.rentvideo.service;

import com.rentvideo.exception.ResourceNotFoundException;
import com.rentvideo.model.entity.Rental;
import com.rentvideo.model.entity.User;
import com.rentvideo.model.entity.Video;
import com.rentvideo.repository.RentalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RentalService {
    private final RentalRepository rentalRepository;
    private final UserService userService;
    private final VideoService videoService;

    public RentalService(RentalRepository rentalRepository,
                         UserService userService,
                         VideoService videoService) {
        this.rentalRepository = rentalRepository;
        this.userService = userService;
        this.videoService = videoService;
    }

    @Transactional
    public Rental rentVideo(Long videoId, String userEmail) {
        User user = userService.findByEmail(userEmail);
        Video video = videoService.findById(videoId);
        if (!video.isAvailable()) {
            throw new IllegalArgumentException("Video is not available for rent");
        }
        long activeCount = rentalRepository.countByUserAndActiveTrue(user);
        if (activeCount >= 2) {
            throw new IllegalArgumentException("User already has two active rentals");
        }
        video.setAvailable(false);
        videoService.update(videoId, video);
        Rental rental = Rental.builder()
                .user(user)
                .video(video)
                .rentedAt(LocalDateTime.now())
                .active(true)
                .build();
        return rentalRepository.save(rental);
    }

    @Transactional
    public void returnVideo(Long videoId, String userEmail) {
        User user = userService.findByEmail(userEmail);
        Video video = videoService.findById(videoId);
        Rental rental = rentalRepository.findByUserAndVideoAndActiveTrue(user, video)
                .orElseThrow(() -> new ResourceNotFoundException("Active rental not found"));
        rental.setActive(false);
        rental.setReturnedAt(LocalDateTime.now());
        rentalRepository.save(rental);
        video.setAvailable(true);
        videoService.update(videoId, video);
    }

    public List<Rental> getActiveRentals(String userEmail) {
        User user = userService.findByEmail(userEmail);
        return rentalRepository.findByUserAndActiveTrue(user);
    }

    /**
     * Return all rentals for the given user (active + returned)
     */
    public List<Rental> getAllRentals(String userEmail) {
        User user = userService.findByEmail(userEmail);
        return rentalRepository.findByUser(user);
    }
}
