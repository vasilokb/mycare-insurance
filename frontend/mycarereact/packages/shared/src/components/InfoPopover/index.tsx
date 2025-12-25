import { FC, memo, ReactNode, useState } from 'react';

import InfoOutlinedIcon from '@mui/icons-material/InfoOutlined';
import { Box, IconButton, Popover } from '@mui/material';

import { useThemeMode } from '../../providers';

interface IProps {
  info: ReactNode;
}

const InfoPopover: FC<IProps> = ({ info }) => {
  const [anchorEl, setAnchorEl] = useState<HTMLAnchorElement | null>(null);
  const isLightMode = useThemeMode()?.mode === 'light';

  const onOpenPopover = (event: React.MouseEvent<HTMLAnchorElement>) => {
    setAnchorEl(event.currentTarget);
  };

  const onClosePopover = () => {
    setAnchorEl(null);
  };

  return (
    <>
      <Popover onClose={onClosePopover} anchorEl={anchorEl} open={!!anchorEl}>
        <Box sx={{ padding: '16px 20px' }}>{info}</Box>
      </Popover>
      <IconButton
        href=''
        onClick={onOpenPopover}
        sx={{ cursor: 'pointer', lineHeight: 0, '&:hover': { color: 'primary.main' } }}
      >
        <InfoOutlinedIcon fill={isLightMode ? '333' : '#fff'} sx={{}} />
      </IconButton>
    </>
  );
};

export default memo(InfoPopover);
