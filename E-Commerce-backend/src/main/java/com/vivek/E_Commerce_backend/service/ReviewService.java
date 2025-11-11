package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.modal.Product;
import com.vivek.E_Commerce_backend.modal.Review;
import com.vivek.E_Commerce_backend.modal.User;
import com.vivek.E_Commerce_backend.request.CreateReviewRequest;

import java.util.List;

public interface ReviewService {

    Review createReview(CreateReviewRequest req, User user, Product product);

    List<Review> getReviewsByProductId(Long productId);

    Review updateReview(Long reviewId, String reviewText, double rating, Long userId) throws Exception;


    void deleteReview(Long reviewId, Long userId) throws Exception;

    Review getReviewById(Long reviewId) throws Exception;
}
