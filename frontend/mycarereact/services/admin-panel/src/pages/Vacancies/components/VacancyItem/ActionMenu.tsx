import React, { useState } from 'react';
import { IconButton, Menu, MenuItem } from '@mui/material';
import MoreVertIcon from '@mui/icons-material/MoreVert';

interface ActionMenuProps {
  actions: string[];
  onActionClick?: (actionName: string) => void;
}

export const ActionMenu: React.FC<ActionMenuProps> = ({ actions, onActionClick }) => {
  const [anchorEl, setAnchorEl] = useState<null | HTMLElement>(null);
  const open = Boolean(anchorEl);

  const handleMenuOpen = (event: React.MouseEvent<HTMLElement>) => {
    setAnchorEl(event.currentTarget);
  };

  const handleMenuClose = () => {
    setAnchorEl(null);
  };

  const handleMenuItemClick = (actionName: string) => {
    onActionClick?.(actionName);
    handleMenuClose();
  };

  return (
    <>
      <IconButton
        aria-label='more'
        id='action-menu-button'
        aria-controls={open ? 'action-menu' : undefined}
        aria-expanded={open ? 'true' : undefined}
        aria-haspopup='true'
        onClick={handleMenuOpen}
      >
        <MoreVertIcon />
      </IconButton>
      <Menu
        id='action-menu'
        MenuListProps={{
          'aria-labelledby': 'action-menu-button',
        }}
        anchorEl={anchorEl}
        open={open}
        onClose={handleMenuClose}
        PaperProps={{
          style: {
            maxHeight: 48 * 4.5,
            width: '150px',
          },
        }}
        anchorOrigin={{
          vertical: 'bottom',
          horizontal: 'right',
        }}
        transformOrigin={{
          vertical: 'top',
          horizontal: 'right',
        }}
      >
        {actions.map((action, index) => (
          <MenuItem key={index} onClick={() => handleMenuItemClick(action)}>
            {action}
          </MenuItem>
        ))}
      </Menu>
    </>
  );
};
