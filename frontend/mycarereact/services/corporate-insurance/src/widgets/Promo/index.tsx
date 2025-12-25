import { FC, memo, useId } from 'react';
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
import { Link } from 'react-router-dom';
import CheckCircleOutlineIcon from '@mui/icons-material/CheckCircleOutline';

import { authRoutes } from 'shared/utils/routes/auth';

import styles from './Promo.module.scss';

export interface IPromoProps {
  title: string;
  options: string[];
  pathRouter: string;
}

const Promo: FC<IPromoProps> = ({ title, options, pathRouter }) => {
  const idText = useId();
  return (
    <Box component='section' className={styles.promo}>
      <Typography variant='h4' component='h2' className={styles.promoTitle}>
        {title}
      </Typography>
      <Box bgcolor='halfVisiblePaper' className={styles.textWrapper}>
        <List>
          {options &&
            options.map((el) => (
              <ListItem key={idText}>
                <ListItemIcon className={styles.listElemMark} sx={{ color: 'primary.main' }}>
                  <CheckCircleOutlineIcon />
                </ListItemIcon>
                <ListItemText className={styles.listItemText} primary={el} />
              </ListItem>
            ))}
        </List>
        <Divider sx={{ marginTop: '30px' }} />
        <Button
          component={Link}
          to={pathRouter}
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

export default memo(Promo);
