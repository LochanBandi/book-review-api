package com.example.bookreview.Controller;

import com.example.bookreview.entity.Review;
import com.example.bookreview.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books/{bookId}/reviews")
public class ReviewController {

    @Autowired
    ReviewService reviewService;

    @GetMapping()
    public List<Review> getAllReviewsByBookId(@PathVariable Long bookId ) {
       return reviewService.getAllReviewsByBookId(bookId);
    }

    @PostMapping()
    public void addReviewToBook(@PathVariable Long bookId, @RequestBody Review review) {
         reviewService.addReviewToBook(bookId , review );
    }

    @DeleteMapping("/{reviewId}")
    public void deleteReviewFromBook(@PathVariable long reviewId) {
        reviewService.deleteReview(reviewId);
    }

    @GetMapping("/average-rating")
    public double getAvgRating(@PathVariable long bookId) {
       return reviewService.getAvgRating(bookId);
    }




}
