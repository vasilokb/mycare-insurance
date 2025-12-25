import Rating from '@mui/material/Rating';
import StarIcon from '@mui/icons-material/Star';
import { Typography } from '@mui/material';
import styles from './reviewCard.module.css';
import { ReviewCardProps } from 'pages/Reviews/reviewsData';

export const ReviewCard: React.FC<ReviewCardProps> = ({ rating, name, text }) => {
  return (
    <li className={styles.reviewCard}>
      <Typography variant='h6'>{name || 'Аноним'}</Typography>
      <Rating
        name='review-rating'
        value={+rating}
        readOnly
        precision={1}
        icon={<StarIcon style={{ color: 'gold' }} />}
        emptyIcon={<StarIcon style={{ color: 'lightgray' }} />}
      />
      <p>
        <span className={styles.reviewCard__text}>{text}</span>
      </p>
    </li>
  );
};
