import { Box, SvgIconTypeMap, Typography } from '@mui/material';
import { FC } from 'react';
import { motion } from 'framer-motion';
import { Link } from 'react-router-dom';

import { OverridableComponent } from '@mui/material/OverridableComponent';

import s from './ServiceItem.module.scss';

export interface ITabProps {
  title: string;
  to: string;
  icon: OverridableComponent<SvgIconTypeMap<object, 'svg'>> & { muiName: string };
}

const ServiceItem: FC<ITabProps> = ({ icon: Icon, title, to }) => {
  return (
    <Box
      component={motion.div}
      whileHover={{ scale: 1.04 }}
      sx={{ backgroundColor: 'background.paper' }}
      className={s.container}
    >
      <Link to={to} style={{ textDecoration: 'none' }}>
        <Icon color="primary" fontSize="large" />
        <Typography color="text.secondary" fontSize={18}>
          {title}
        </Typography>
      </Link>
    </Box>
  );
};

export default ServiceItem;
