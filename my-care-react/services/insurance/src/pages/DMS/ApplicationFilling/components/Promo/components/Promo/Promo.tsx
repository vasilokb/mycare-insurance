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
import { insuranceRoutes } from 'shared/utils/routes/insurance';

const promoListData = [
  {
    text: 'Экономьте от 70 до 100%',
  },
  {
    text: 'Более 5000 клиник по всей России',
  },
  {
    text: 'Круглосуточная запись в клиники',
  },
  {
    text: 'Оплата в рассрочку',
  },
];

const Promo = () => {
  return (
    <Box component="section" className={styles.promo}>
      <Typography variant="h4" component="h2" className={styles.promoTitle}>
        Добровольное Медицинское Страхование
      </Typography>
      <Box component="div" bgcolor="halfVisiblePaper" className={styles.textWrapper}>
        <List>
          {promoListData.map((el) => (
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
          to={insuranceRoutes.health.dms.form}
          sx={{
            marginTop: '30px',
            padding: '10px 40px',
          }}
          className={styles.promoBtn}
          variant="contained"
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
            variant="body1"
            component="p"
            className={styles.promoAuthLink}
          >
            Регистрация в личном кабинете*
          </Typography>
        </Link>
      </Box>
    </Box>
  );
};

export default Promo;
