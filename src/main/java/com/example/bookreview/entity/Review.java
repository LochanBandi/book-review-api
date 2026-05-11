package com.example.bookreview.entity;

import jakarta.persistence.*;

@Entity
public class Review {
    @Id
    @GeneratedValue
    private Long id;
    private String comment;
    private Integer rating;

    @ManyToOne
    private Book book;




    public Review() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment= comment;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }
}
