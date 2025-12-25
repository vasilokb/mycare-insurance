import { FC, Fragment, useState } from 'react';
import { Link } from 'react-router-dom';
import styles from './NavElement.module.scss';
import { Box, Divider, Typography } from '@mui/material';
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
        <button
          onMouseEnter={handleActiveMenu}
          className={classNames(styles.dropdownBtn, { [styles.activeBtn]: isActive })}
        >
          {title}
        </button>
        <Box
          component="ul"
          bgcolor="background.paper"
          className={classNames(styles.dropdownContent, { [styles.activeMenu]: isActive })}
        >
          {(options as Option[]).map(({ title, path }, i) => {
            return (
              <Fragment key={title}>
                <Box
                  component="li"
                  sx={{
                    '&:hover': {
                      backgroundColor: 'hoverPaper',
                    },
                  }}
                  className={styles.dropdownElem}
                >
                  <Link className={styles.link} to={path}>
                    <Typography color="text.secondary">{title}</Typography>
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
        <Link
          to={options.options}
          className={classNames(styles.dropdownBtn, { [styles.activeBtn]: isActive })}
        >
          {title}
        </Link>
      </div>
    );
  }
};
