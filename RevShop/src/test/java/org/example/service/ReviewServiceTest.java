package org.example.service;

import org.example.dao.ReviewDao;
import org.example.model.Review;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ReviewServiceTest {

    @Mock
    private ReviewDao reviewDao;

    @InjectMocks
    private ReviewService reviewService;

    @Test
    void testAddReview_success() {
        when(reviewDao.addReview(any(Review.class))).thenReturn(true);

        reviewService.addReview(1, 10, 5, "Great product!");

        verify(reviewDao, times(1)).addReview(any(Review.class));
    }

    @Test
    void testAddReview_failure() {
        when(reviewDao.addReview(any(Review.class))).thenReturn(false);

        reviewService.addReview(1, 10, 5, "Great product!");

        verify(reviewDao, times(1)).addReview(any(Review.class));
    }

    @Test
    void testUpdateReview_success() {
        when(reviewDao.updateReview(any(Review.class))).thenReturn(true);

        reviewService.updateReview(1, 10, 4, "Updated review");

        verify(reviewDao, times(1)).updateReview(any(Review.class));
    }

    @Test
    void testDeleteReview_success() {
        when(reviewDao.deleteReview(anyInt(), anyInt())).thenReturn(true);

        reviewService.deleteReview(1, 10);

        verify(reviewDao, times(1)).deleteReview(eq(1), eq(10));
    }

    @Test
    void testGetProductReviews_returnsReviews() {
        Review review1 = new Review();
        review1.setRating(5);
        Review review2 = new Review();
        review2.setRating(4);

        when(reviewDao.getReviewsByProduct(anyInt())).thenReturn(Arrays.asList(review1, review2));

        reviewService.getProductReviews(10);

        verify(reviewDao, times(1)).getReviewsByProduct(eq(10));
    }

    @Test
    void testGetProductReviews_emptyList() {
        when(reviewDao.getReviewsByProduct(anyInt())).thenReturn(Collections.emptyList());

        reviewService.getProductReviews(999);

        verify(reviewDao, times(1)).getReviewsByProduct(eq(999));
    }

    @Test
    void testGetBuyerReview_found() {
        Review review = new Review();
        review.setRating(5);

        when(reviewDao.getReviewByBuyerAndProduct(anyInt(), anyInt())).thenReturn(review);

        reviewService.getBuyerReview(1, 10);

        verify(reviewDao, times(1)).getReviewByBuyerAndProduct(eq(1), eq(10));
    }

    @Test
    void testGetProductAverageRating() {
        when(reviewDao.getAverageRating(anyInt())).thenReturn(4.5);

        reviewService.getProductAverageRating(10);

        verify(reviewDao, times(1)).getAverageRating(eq(10));
    }
}
