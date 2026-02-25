package com.rentvideo.repository;

import com.rentvideo.model.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<Video, Long> {
    // return only videos that are currently available for rent
    java.util.List<Video> findByAvailableTrue();
}