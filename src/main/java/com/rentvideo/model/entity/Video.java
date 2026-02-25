package com.rentvideo.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "videos")
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String director;

    @Column(nullable = false)
    private String genre;

    @Column(nullable = false)
    private boolean available = true;

    public Video() {}

    public Video(Long id, String title, String director, String genre, boolean available) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.genre = genre;
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public static VideoBuilder builder() {
        return new VideoBuilder();
    }

    public static class VideoBuilder {
        private Long id;
        private String title;
        private String director;
        private String genre;
        private boolean available = true;

        public VideoBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public VideoBuilder title(String title) {
            this.title = title;
            return this;
        }

        public VideoBuilder director(String director) {
            this.director = director;
            return this;
        }

        public VideoBuilder genre(String genre) {
            this.genre = genre;
            return this;
        }

        public VideoBuilder available(boolean available) {
            this.available = available;
            return this;
        }

        public Video build() {
            return new Video(id, title, director, genre, available);
        }
    }
}
