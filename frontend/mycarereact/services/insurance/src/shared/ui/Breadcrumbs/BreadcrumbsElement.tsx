import { Link } from 'react-router-dom';
import Breadcrumbs from '@mui/material/Breadcrumbs';
import { Typography } from '@mui/material';
import HomeIcon from '@mui/icons-material/Home';
import styles from './BreadcrumbsElement.module.scss';

export type LinkType = {
  text: string;
  to: string;
};

interface Props {
  links: LinkType[];
}
console.log('Insurince  BreadcrumbsElement module');

// TODO перенести в shared
export const BreadcrumbsElement = ({ links }: Props) => {
  console.log('Insurince  BreadcrumbsElement component');
  return (
    <div className={styles.breadcrumbsWrapperCorporate}>
      <Breadcrumbs className={styles.breadcrumbs} aria-label='breadcrumb'>
        <Link to='/' className={styles.link} data-testid='link'>
          <HomeIcon
            sx={{ mr: 0.5, width: '30px', height: '30px', color: 'primary.light' }}
            fontSize='inherit'
          />
          <Typography className={styles.text} color='text.secondary'>
            Домашняя страница
          </Typography>
        </Link>
        {links.map(({ text, to }, i) => {
          if (i === links.length - 1) {
            return (
              <Typography key={text} className={styles.text} color='text.primary'>
                {text}
              </Typography>
            );
          }
          return (
            <Link key={text} to={to} className={styles.link} data-testid='link'>
              <Typography key={text} className={styles.text} color='text.secondary'>
                {text}
              </Typography>
            </Link>
          );
        })}
      </Breadcrumbs>
    </div>
  );
};
