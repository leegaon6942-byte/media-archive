package com.example.demo;

import java.time.LocalDate;

public abstract class Media {
    protected Long id; // 💡 고유 번호 추가
    protected String title;
    protected String genre;
    protected double rating;
    protected String comment;
    protected LocalDate recordDate;

    public Media(String title, String genre, double rating, String comment, LocalDate recordDate) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.comment = comment;
        this.recordDate = recordDate;
    }

    public abstract String getType();
    public abstract String getHighlightPhrase();

    // Getter & Setter들
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public LocalDate getRecordDate() { return recordDate; }
    public void setRecordDate(LocalDate recordDate) { this.recordDate = recordDate; }
}

class Book extends Media {
    private String author;
    private String publisher;
    private boolean isCompleted;

    public Book(String title, String genre, double rating, String comment, LocalDate recordDate, String author, String publisher, boolean isCompleted) {
        super(title, genre, rating, comment, recordDate);
        this.author = author;
        this.publisher = publisher;
        this.isCompleted = isCompleted;
    }
    @Override public String getType() { return "도서"; }
    @Override public String getHighlightPhrase() { return "📖 기억에 남는 구절: " + comment; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { isCompleted = completed; }
}

class Movie extends Media {
    private String directorAndCast;
    private String platform;
    private String famousLine;

    public Movie(String title, String genre, double rating, String comment, LocalDate recordDate, String directorAndCast, String platform, String famousLine) {
        super(title, genre, rating, comment, recordDate);
        this.directorAndCast = directorAndCast;
        this.platform = platform;
        this.famousLine = famousLine;
    }
    @Override public String getType() { return "영화"; }
    @Override public String getHighlightPhrase() { return "🎬 기억에 남는 명대사: " + famousLine; }
    
    public String getDirectorAndCast() { return directorAndCast; }
    public void setDirectorAndCast(String directorAndCast) { this.directorAndCast = directorAndCast; }
    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }
    public String getFamousLine() { return famousLine; }
    public void setFamousLine(String famousLine) { this.famousLine = famousLine; }
}

class Music extends Media {
    private String artist;
    private String album;

    public Music(String title, String genre, double rating, String comment, LocalDate recordDate, String artist, String album) {
        super(title, genre, rating, comment, recordDate);
        this.artist = artist;
        this.album = album;
    }
    @Override public String getType() { return "음악"; }
    @Override public String getHighlightPhrase() { return "🎵 마음에 드는 가사: " + comment; }
    
    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }
    public String getAlbum() { return album; }
    public void setAlbum(String album) { this.album = album; }
}