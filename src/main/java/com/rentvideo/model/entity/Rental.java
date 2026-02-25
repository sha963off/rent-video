package com.rentvideo.model.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "rentals")
public class Rental {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "video_id")
    private Video video;

    @Column(name = "rented_at", nullable = false)
    private LocalDateTime rentedAt;

    @Column(name = "returned_at")
    private LocalDateTime returnedAt;

    @Column(nullable = false)
    private boolean active = true;

    public Rental() {}

    public Rental(Long id, User user, Video video, LocalDateTime rentedAt, LocalDateTime returnedAt, boolean active) {
        this.id = id;
        this.user = user;
        this.video = video;
        this.rentedAt = rentedAt;
        this.returnedAt = returnedAt;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Video getVideo() {
        return video;
    }

    public void setVideo(Video video) {
        this.video = video;
    }

    public LocalDateTime getRentedAt() {
        return rentedAt;
    }

    public void setRentedAt(LocalDateTime rentedAt) {
        this.rentedAt = rentedAt;
    }

    public LocalDateTime getReturnedAt() {
        return returnedAt;
    }

    public void setReturnedAt(LocalDateTime returnedAt) {
        this.returnedAt = returnedAt;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public static RentalBuilder builder() {
        return new RentalBuilder();
    }

    public static class RentalBuilder {
        private Long id;
        private User user;
        private Video video;
        private LocalDateTime rentedAt;
        private LocalDateTime returnedAt;
        private boolean active = true;

        public RentalBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public RentalBuilder user(User user) {
            this.user = user;
            return this;
        }

        public RentalBuilder video(Video video) {
            this.video = video;
            return this;
        }

        public RentalBuilder rentedAt(LocalDateTime rentedAt) {
            this.rentedAt = rentedAt;
            return this;
        }

        public RentalBuilder returnedAt(LocalDateTime returnedAt) {
            this.returnedAt = returnedAt;
            return this;
        }

        public RentalBuilder active(boolean active) {
            this.active = active;
            return this;
        }

        public Rental build() {
            return new Rental(id, user, video, rentedAt, returnedAt, active);
        }
    }
}
