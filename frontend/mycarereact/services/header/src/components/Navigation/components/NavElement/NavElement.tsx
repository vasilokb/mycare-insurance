import { FC, Fragment, useState } from 'react';
import { Link } from 'react-router-dom';
import styles from './NavElement.module.scss';
import { Box, Button, Divider, Typography } from '@mui/material';
import classNames from 'classnames';

interface Option {
  title: string;
  path: string;
}

interface Props {
  title: string;
  options: Option[] | string;
}

export const NavElement: FC<Props> = ({ title, options }) => {
  const [isActive, setActive] = useState(false);

  const handleActiveMenu = () => {
    setActive(true);
  };

  const handleCloseMenu = () => {
    setActive(false);
  };
  if (options.length) {
    return (
      <div onMouseLeave={handleCloseMenu} className={styles.dropdown}>
        <Button
          sx={{
            bgcolor: 'background.primary',
            color: 'text.header_color',
            fontFamily: 'Inter',
            fontSize: '16px',
            fontWeight: '400',
          }}
          onMouseEnter={handleActiveMenu}
          className={classNames(styles.dropdownBtn, { [styles.activeBtn]: isActive })}
        >
          {title}
        </Button>
        <Box
          component='ul'
          bgcolor='background.paper'
          className={classNames(styles.dropdownContent, { [styles.activeMenu]: isActive })}
        >
          {(options as Option[]).map(({ title, path }, i) => {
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
                    <Typography
                      variant='h4_host'
                      color='text.primary'
                      sx={{ fontSize: '16px', fontWeight: '400', fontFamily: 'Inter' }}
                    >
                      {title}
                    </Typography>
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
      <Box onMouseLeave={handleCloseMenu} className={styles.dropdown}>
        <Link
          to={options.options}
          className={classNames(styles.dropdownBtn, { [styles.activeBtn]: isActive })}
        >
          <Typography
            variant='h4_host'
            color='text.header_color'
            sx={{ fontSize: '16px', fontWeight: '400' }}
          >
            {title}
          </Typography>
        </Link>
      </Box>
    );
  }
};
