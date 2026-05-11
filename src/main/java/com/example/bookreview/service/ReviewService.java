package com.example.bookreview.service;

import com.example.bookreview.entity.Book;
import com.example.bookreview.entity.Review;
import com.example.bookreview.repository.BookRepository;
import com.example.bookreview.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;
    @Autowired
    private BookRepository bookRepository;

    public List<Review> getAllReviewsByBookId(Long bookId) {
        List<Review> listOfReviews = reviewRepository.findByBook_BookId(bookId);
        return listOfReviews;
    }

    public void addReviewToBook(Long bookId, Review review) {
        Book book = bookRepository.findById(bookId).get();
        review.setBook(book);
        reviewRepository.save(review);

    }

    public void deleteReview(Long reviewId) {
        reviewRepository.deleteById(reviewId);
    }


    public double getAvgRating(Long bookId) {
        List<Review> listOfReviews = getAllReviewsByBookId(bookId);
        double sum = 0;
        double n = listOfReviews.size();
        double avg = 0;

        if(n==0){
            return 0;
        }
        for (Review r : listOfReviews) {
            if (r.getRating() != null) {
                sum += r.getRating();
            }
        }

        return avg = sum / n;
    }
}
