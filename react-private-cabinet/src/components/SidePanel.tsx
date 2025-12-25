import { NavLink, useLocation } from 'react-router-dom';
import { Box, ButtonBase, List, ListItemButton, Typography } from '@mui/material';
import { personalRoutes } from 'router/routes';
import type { PersonalRoute } from 'router/routeTypes';
import { useLayoutEffect, useRef, useState } from 'react';
import { ChevronLeft, ChevronRight } from '@mui/icons-material';
import s from './styles/SidePanel.module.css';

export const SidePanel = () => {
  const ref = useRef<HTMLDivElement>(null);
  const [isCollapsed, setIsCollapsed] = useState(window.screen.width <= 800);

  useLayoutEffect(() => {
    if (isCollapsed) {
      ref.current.style.maxWidth = '50px';
      return;
    }
    ref.current.style.maxWidth = '';
  }, [isCollapsed]);

  const handleCollapse = () => {
    setIsCollapsed(!isCollapsed);
  };

  return (
    <Box
      component="aside"
      ref={ref}
      sx={{
        bgcolor: 'background.paper',
        color: 'text.primary',
      }}
      boxShadow={4}
      className={s.aside}
    >
      <nav className={s.nav}>
        <div className={s.chevronWrapper}>
          <ButtonBase
            onClick={handleCollapse}
            className={s.chevron}
            aria-expanded={!isCollapsed}
            aria-label="toggle menu to collapse"
          >
            {isCollapsed ? (
              <ChevronRight fontSize="medium" sx={{ color: 'primary.main' }} />
            ) : (
              <ChevronLeft fontSize="medium" sx={{ color: 'primary.main' }} />
            )}
          </ButtonBase>
        </div>
        <List role="tablist">
          {Object.values(personalRoutes).map((route, i, arr) => (
            <NavListItem
              key={route.label}
              route={route}
              aria-setsize={arr.length}
              aria-posinset={i + 1}
            />
          ))}
        </List>
      </nav>
    </Box>
  );
};

const NavListItem = ({ route }: { route: PersonalRoute }) => {
  const location = useLocation();
  const { path, label, Icon } = route;
  const isActive = location.pathname === path;

  return (
    <li role="tab" aria-selected={isActive}>
      <NavLink to={path} className={s.link}>
        <ListItemButton
          sx={{
            color: isActive ? 'text.contrast' : 'text.info',
            backgroundColor: isActive && 'primary.main',
            ':hover': {
              backgroundColor: isActive ? 'primary.light' : 'background.divider',
            },
          }}
          className={s.button}
        >
          <Icon />
          <Typography variant="body1">{label}</Typography>
        </ListItemButton>
      </NavLink>
    </li>
  );
};

// TODO add Burger Icon for small screens & adjust side panel to header
