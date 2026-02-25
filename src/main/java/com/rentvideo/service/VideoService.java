package com.rentvideo.service;

import com.rentvideo.model.entity.Video;
import com.rentvideo.repository.VideoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoService {
    private final VideoRepository videoRepository;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    public List<Video> findAll() {
        // only show videos that are currently available for rent
        return videoRepository.findByAvailableTrue();
    }

    public Video findById(Long id) {
        return videoRepository.findById(id)
                .orElseThrow(() -> new com.rentvideo.exception.ResourceNotFoundException("Video not found"));
    }

    public Video create(Video video) {
        video.setAvailable(true);
        return videoRepository.save(video);
    }

    public Video update(Long id, Video updated) {
        Video existing = findById(id);
        existing.setTitle(updated.getTitle());
        existing.setDirector(updated.getDirector());
        existing.setGenre(updated.getGenre());
        existing.setAvailable(updated.isAvailable());
        return videoRepository.save(existing);
    }

    public void delete(Long id) {
        videoRepository.deleteById(id);
    }
}