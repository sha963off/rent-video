package com.rentvideo.repository;

import com.rentvideo.model.entity.Rental;
import com.rentvideo.model.entity.User;
import com.rentvideo.model.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RentalRepository extends JpaRepository<Rental, Long> {
    List<Rental> findByUserAndActiveTrue(User user);
    long countByUserAndActiveTrue(User user);
    Optional<Rental> findByUserAndVideoAndActiveTrue(User user, Video video);

    // all rentals (active and returned) for a user
    List<Rental> findByUser(User user);
}
