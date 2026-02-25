package com.rentvideo.controller;

import com.rentvideo.controller.dto.VideoDTO;
import com.rentvideo.model.entity.Video;
import com.rentvideo.service.VideoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/videos")
public class VideoController {
    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping
    public List<Video> listAll() {
        return videoService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Video> getById(@PathVariable Long id) {
        Video video = videoService.findById(id);
        return ResponseEntity.ok(video);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Video> create(@Valid @RequestBody VideoDTO dto) {
        Video video = Video.builder()
                .title(dto.getTitle())
                .director(dto.getDirector())
                .genre(dto.getGenre())
                .available(dto.isAvailable())
                .build();
        Video saved = videoService.create(video);
        return ResponseEntity.ok(saved);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Video> update(@PathVariable Long id, @Valid @RequestBody VideoDTO dto) {
        Video updated = Video.builder()
                .title(dto.getTitle())
                .director(dto.getDirector())
                .genre(dto.getGenre())
                .available(dto.isAvailable())
                .build();
        Video saved = videoService.update(id, updated);
        return ResponseEntity.ok(saved);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        videoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}