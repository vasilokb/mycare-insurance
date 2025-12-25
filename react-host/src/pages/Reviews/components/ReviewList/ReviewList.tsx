/* eslint-disable react/prop-types */
import { useState, useEffect } from 'react';
import { Box, Typography, Button, Rating, Pagination } from '@mui/material';
import CheckCircleOutlineIcon from '@mui/icons-material/CheckCircleOutline';
import type { Review } from '../../reviewsData';
import { getReviews } from 'api/infoServiceApi';
import styles from './reviewList.module.css';

const companyIconPath = '/favicon.ico';

const reviewsPerPage = 10;

export const ReviewList: React.FC = () => {
  const [reviews, setReviews] = useState<Review[]>([]);
  const [expandedReviewId, setExpandedReviewId] = useState<number | null>(null);
  const [currentPage, setCurrentPage] = useState(1);

  useEffect(() => {
    const fetchReviews = async () => {
      try {
        const reviewsData = await getReviews();
        setReviews(reviewsData);
      } catch (error) {
        // console.error('Failed to fetch reviews:', error);
      }
    };

    fetchReviews();
  }, []);

  const toggleReview = (id: number) => {
    setExpandedReviewId(expandedReviewId === id ? null : id);
  };

  const handlePageChange = (event: React.ChangeEvent<unknown>, page: number) => {
    setCurrentPage(page);
  };

  const indexOfLastReview = currentPage * reviewsPerPage;
  const indexOfFirstReview = indexOfLastReview - reviewsPerPage;
  const currentReviews = reviews.slice(indexOfFirstReview, indexOfLastReview);

  return (
    <Box sx={{ margin: 2 }}>
      {currentReviews.map((review) => {
        const isExpanded = expandedReviewId === review.id;
        const isLongReview = review.text.length > 200;
        const displayedText = isExpanded ? review.text : review.text.slice(0, 200);
        return (
          <Box key={review.id} className={styles.reviewBox}>
            <Box className={styles.reviewHeader}>
              <Typography variant="body1" className={styles.userName}>
                {review.user_name}
                {!review.is_individual && (
                  <CheckCircleOutlineIcon className={styles.verifiedIcon} style={{ margin: '0' }} />
                )}
              </Typography>
              <Typography variant="body2" className={styles.reviewDate}>
                {review.publication_date}
              </Typography>
            </Box>
            <Rating name="read-only" value={review.rating} readOnly={true} />
            <Typography variant="body1" className={styles.reviewText}>
              {displayedText}
              {!isExpanded && isLongReview && '...'}
            </Typography>
            {isLongReview && (
              <Button
                variant="text"
                onClick={() => toggleReview(review.id)}
                className={styles.readMoreButton}
              >
                {isExpanded ? 'Свернуть' : 'Читать всё'}
              </Button>
            )}
            {review.ins_response && (
              <Box className={styles.insResponse}>
                <Typography variant="body2" color="textSecondary">
                  <img src={companyIconPath} alt="Company Icon" className={styles.companyIcon} />
                  My Care
                </Typography>
                <Typography variant="body2">{review.ins_response}</Typography>
              </Box>
            )}
          </Box>
        );
      })}
      {reviews.length > reviewsPerPage && (
        <Pagination
          count={Math.ceil(reviews.length / reviewsPerPage)}
          page={currentPage}
          onChange={handlePageChange}
          sx={{ display: 'flex', justifyContent: 'center', marginTop: 2 }}
        />
      )}
    </Box>
  );
};
