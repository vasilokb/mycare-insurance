import { FC, memo } from 'react';
import { Link } from 'react-router-dom';
import Breadcrumbs from '@mui/material/Breadcrumbs';
import { Typography } from '@mui/material';

import HomeIcon from '@mui/icons-material/Home';
import styles from './BreadcrumbsElement.module.scss';

export interface Link {
  text: string;
  to: string;
}

interface Props {
  links: Link[];
}

const BreadcrumbsElement: FC<Props> = ({ links }) => {
  return (
    <div className={styles.breadcrumbsWrapper}>
      <Breadcrumbs className={styles.breadcrumbs} aria-label='breadcrumb'>
        {links.map(({ text, to }, i) => {
          if (i === 0) {
            return (
              <Link key={text} to={to} className={styles.link} data-testid='link'>
                <HomeIcon
                  sx={{ mr: 0.5, width: '30px', height: '30px', color: 'primary.light' }}
                  fontSize='inherit'
                />
                <Typography key={text} className={styles.text} color='text.secondary'>
                  {text}
                </Typography>
              </Link>
            );
          }
          if (i === links.length - 1) {
            return (
              <Typography key={text} className={styles.text} color='text.primary'>
                {text}
              </Typography>
            );
          } else {
            return (
              <Link key={text} to={to} className={styles.link} data-testid='link'>
                <Typography key={text} className={styles.text} color='text.secondary'>
                  {text}
                </Typography>
              </Link>
            );
          }
        })}
      </Breadcrumbs>
    </div>
  );
};

export default memo(BreadcrumbsElement);
