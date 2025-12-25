import { FC } from 'react';
import { Link } from 'react-router-dom';
import { Link as MaterialLink } from '@mui/material';

import { hostRoutes } from 'shared/routes/host';

import styles from './styles.module.scss';

// import Logo from '/public/icons/logoFooter.svg';

export const Footer: FC = () => {
  return (
    <footer className={styles.footer}>
      {/* <div className={styles.block}>
        <Logo className={styles.logo} />
      </div> */}

      <div className={styles.block}>
        <p className={styles.title}>Главный офис:</p>
        <p className={styles.text}>г. Москва, улица Новый Арбат, дом 15</p>
      </div>

      <div className={styles.block}>
        <p className={styles.title}>Связаться с нами:</p>
        <p className={styles.text}>
          +7 (495) 177-37-37 <br />
          <span className={styles.smallText}>
            Стоимость звонка зависит от тарифа вашего мобильного оператора
          </span>
        </p>
      </div>
      <div className={styles.block}>
        <MaterialLink
          component={Link}
          to={hostRoutes.reviews}
          className={styles.link}
          sx={{ textDecoration: 'none', fontStyle: 'italic', color: 'inherit' }}
        >
          Отзывы клиентов <br />
        </MaterialLink>
        <MaterialLink
          component={Link}
          className={styles.link}
          to={hostRoutes.vacancies}
          sx={{ textDecoration: 'none', fontStyle: 'italic', color: 'inherit' }}
        >
          Вакансии <br />
        </MaterialLink>
        <MaterialLink
          component={Link}
          className={styles.link}
          to={hostRoutes.map}
          sx={{ textDecoration: 'none', fontStyle: 'italic', color: 'inherit' }}
        >
          Наши офисы <br />
        </MaterialLink>
        <MaterialLink
          component={Link}
          className={styles.link}
          to={hostRoutes.aboutCompany}
          sx={{ textDecoration: 'none', fontStyle: 'italic', color: 'inherit' }}
        >
          О компании <br />
        </MaterialLink>
      </div>
    </footer>
  );
};
