import { FC, memo } from 'react';
import { Link } from 'react-router-dom';

import Breadcrumbs from '@mui/material/Breadcrumbs';
import { Typography } from '@mui/material';

import HomeIcon from '@mui/icons-material/Home';
import KeyboardArrowRightIcon from '@mui/icons-material/KeyboardArrowRight';

import './Breadcrumbs.css';

export interface Link {
  text: string;
  to: string;
}

export interface IBreadcrumbsProps {
  links: Link[];
}

const BreadcrumbsElement: FC<IBreadcrumbsProps> = ({ links }) => {
  return (
    <Breadcrumbs
      separator={<KeyboardArrowRightIcon color='primary' />}
      className='ui-breadcrumbs-breadcrumbs'
      aria-label='breadcrumb'
    >
      <Link to='/' className='ui-breadcrumbs-link' data-testid='link'>
        <HomeIcon sx={{ mr: 0.5, color: 'primary.light' }} fontSize='small' />
        <Typography className='ui-breadcrumbs-text' color='text.secondary'>
          Домашняя страница
        </Typography>
      </Link>
      {links.map(({ text, to }, i) => {
        if (i === links.length - 1) {
          return (
            <Typography key={text} className='ui-breadcrumbs-text' color='text.primary'>
              {text}
            </Typography>
          );
        }
        return (
          <Link key={text} to={to} className='ui-breadcrumbs-link' data-testid='link'>
            <Typography key={text} className='ui-breadcrumbs-text' color='text.secondary'>
              {text}
            </Typography>
          </Link>
        );
      })}
    </Breadcrumbs>
  );
};
export default memo(BreadcrumbsElement);
