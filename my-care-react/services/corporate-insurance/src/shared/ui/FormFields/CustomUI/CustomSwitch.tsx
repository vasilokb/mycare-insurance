import styled from '@emotion/styled';
import { Switch, Theme, alpha } from '@mui/material';

export const CustomSwitch = styled(Switch)(({ theme }) => ({
  '& .MuiSwitch-switchBase.Mui-checked': {
    color: '#3de98a',
    '&:hover': {
      backgroundColor: alpha('#3de98a', (theme as Theme).palette.action.hoverOpacity),
    },
  },
  '& .MuiSwitch-switchBase.Mui-checked + .MuiSwitch-track': {
    backgroundColor: '#3de98a',
  },
  '& .Mui-disabled': {
    '& .MuiSwitch-track': {
      backgroundColor: '#3de98a',
    },
    '& .MuiSwitch-thumb': {
      backgroundColor: '#3de98a',
    },
  },
}));
