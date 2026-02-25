package com.rentvideo.service;

import com.rentvideo.exception.ResourceNotFoundException;
import com.rentvideo.model.entity.Video;
import com.rentvideo.repository.VideoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@org.junit.jupiter.api.Disabled("mockito compatibility issues on Java 25")
class VideoServiceTest {
    private VideoRepository videoRepository;
    private VideoService videoService;

    @BeforeEach
    void setup() {
        videoRepository = Mockito.mock(VideoRepository.class);
        videoService = new VideoService(videoRepository);
    }

    @Test
    void findById_existing_returns() {
        Video v = new Video(1L, "Title", "Dir", "Genre", true);
        when(videoRepository.findById(1L)).thenReturn(Optional.of(v));
        Video found = videoService.findById(1L);
        assertEquals("Title", found.getTitle());
    }

    @Test
    void findById_missing_throws() {
        when(videoRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> videoService.findById(1L));
    }

    @Test
    void findAll_onlyAvailable() {
        Video v1 = new Video(1L, "A", "D", "G", true);
        Video v2 = new Video(2L, "B", "E", "H", false);
        when(videoRepository.findByAvailableTrue()).thenReturn(List.of(v1));
        List<Video> list = videoService.findAll();
        assertEquals(1, list.size());
        assertTrue(list.get(0).isAvailable());
    }
}