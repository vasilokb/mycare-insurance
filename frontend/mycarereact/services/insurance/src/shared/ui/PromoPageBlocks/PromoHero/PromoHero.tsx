import {
  Box,
  Typography,
  List,
  ListItem,
  ListItemIcon,
  ListItemText,
  Divider,
  Button,
} from '@mui/material';
import CheckCircleOutlineIcon from '@mui/icons-material/CheckCircleOutline';
import { Link } from 'react-router-dom';
import { authRoutes } from 'shared/utils/routes/auth';
import styles from './Promo.module.scss';

type Benefit = {
  text: string;
};

type Props = {
  benefits: Benefit[];
  backgroundPath: string;
  title: string;
};

export const PromoHero = ({
  benefits = [],
  backgroundPath = '/images/DMSHero.webp',
  title,
}: Props) => {
  return (
    <Box
      component='section'
      className={styles.promo}
      sx={{ backgroundImage: `url(${backgroundPath})` }}
    >
      <Typography variant='h4' component='h2' className={styles.promoTitle}>
        {title}
      </Typography>
      <Box component='div' bgcolor='halfVisiblePaper' className={styles.textWrapper}>
        <List>
          {benefits.map((el) => (
            <ListItem key={el.text}>
              <ListItemIcon className={styles.listElemMark} sx={{ color: 'primary.main' }}>
                <CheckCircleOutlineIcon />
              </ListItemIcon>
              <ListItemText className={styles.listItemText} primary={el.text} />
            </ListItem>
          ))}
        </List>
        <Divider sx={{ marginTop: '30px' }} />
        <Button
          component={Link}
          to='./filling'
          sx={{
            marginTop: '30px',
            padding: '10px 40px',
          }}
          className={styles.promoBtn}
          variant='contained'
        >
          Оформить
        </Button>
        <Link to={authRoutes.auth}>
          <Typography
            sx={{
              color: 'info.dark',
              marginTop: '30px',
              textDecoration: 'underline',
            }}
            variant='body1'
            component='p'
            className={styles.promoAuthLink}
          >
            Регистрация в личном кабинете*
          </Typography>
        </Link>
      </Box>
    </Box>
  );
};
