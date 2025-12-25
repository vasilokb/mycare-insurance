import { FC, Fragment, useState } from 'react';
import classNames from 'classnames';
import { Link } from 'react-router-dom';
import { Box, Divider, Typography } from '@mui/material';

import styles from './DraverNavItem.module.scss';

interface IOption {
  title: string;
  path: string;
}

interface IProps {
  title: string;
  options: IOption[] | IOption;
}

export const DrawerNavItem: FC<IProps> = ({ title, options }) => {
  const [isActive, setActive] = useState(false);

  const handleActiveMenu = () => {
    setActive(true);
  };

  const handleCloseMenu = () => {
    setActive(false);
  };

  if (Array.isArray(options)) {
    return (
      <div onMouseLeave={handleCloseMenu} className={styles.dropdown}>
        <Box
          component='button'
          sx={{
            '&:hover': {
              backgroundColor: 'background.default',
            },
          }}
          onMouseEnter={handleActiveMenu}
          className={classNames(styles.dropdownBtn, { [styles.activeBtn]: isActive })}
        >
          <Typography color='text.secondary'>{title}</Typography>
        </Box>
        <Box
          component='ul'
          bgcolor='background.paper'
          className={classNames(styles.dropdownContent, { [styles.activeMenu]: isActive })}
        >
          {options.map(({ title, path }, i) => {
            return (
              <Fragment key={title}>
                <Box
                  component='li'
                  sx={{
                    '&:hover': {
                      backgroundColor: 'hoverPaper',
                    },
                  }}
                  className={styles.dropdownElem}
                >
                  <Link className={styles.link} to={path}>
                    <Typography color='text.secondary'>{title}</Typography>
                  </Link>
                </Box>
                {i + 1 !== options.length && <Divider />}
              </Fragment>
            );
          })}
        </Box>
      </div>
    );
  } else {
    return (
      <div onMouseLeave={handleCloseMenu} className={styles.dropdown}>
        <Box
          component={Link}
          to={(options as IOption).path}
          sx={{
            '&:hover': {
              backgroundColor: 'background.default',
            },
            color: 'text.secondary',
          }}
          onMouseEnter={handleActiveMenu}
          className={classNames(styles.dropdownBtn, { [styles.activeBtn]: isActive })}
        >
          {title}
        </Box>
      </div>
    );
  }
};
