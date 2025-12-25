import { FC } from 'react';
import { ListItemButton, ListItemIcon, Typography } from '@mui/material';

interface SidebarButtonProps {
  icon: JSX.Element;
  text: string;
  onClick: () => void;
  active?: boolean;
  className?: string;
}

export const SidebarButton: FC<SidebarButtonProps> = ({
  icon,
  text,
  onClick,
  active,
  className,
}) => (
  <ListItemButton
    className={className}
    sx={{
      display: 'flex',
      flexDirection: 'row',
      justifyContent: 'flex-start',
      alignItems: 'center',
      minHeight: '48px',
      backgroundColor: active ? '#ffffff' : 'transparent',
      borderRadius: '10px',
      margin: '6px 12px auto 12px',
      height: '48px',
      width: '100%',
      '&:hover': {
        backgroundColor: '#ffffff',
      },
    }}
    onClick={onClick}
  >
    <ListItemIcon
      sx={{
        minWidth: 0,
        justifyContent: 'center',
        color: active ? '#000000' : '#606A7D',
        width: '20px',
        height: '20px',
        marginRight: '10px',
        marginTop: '0',
        '& svg': {
          width: '100%',
          height: '100%',
          display: 'block',
        },
      }}
    >
      {icon}
    </ListItemIcon>
    <Typography
      variant='body1'
      sx={{
        fontSize: '14px',
        fontWeight: 500,
        color: active ? '#000000' : '#606A7D',
        textAlign: 'left',
        alignContent: 'center',
        flexGrow: 1,
        whiteSpace: 'nowrap',
      }}
    >
      {text}
    </Typography>
  </ListItemButton>
);

export default SidebarButton;
