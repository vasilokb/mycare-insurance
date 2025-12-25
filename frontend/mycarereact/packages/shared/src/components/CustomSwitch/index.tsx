import styled from '@emotion/styled';
import { Switch, Theme, alpha } from '@mui/material';

const COLOR = '#3de98a';

const CustomSwitch = styled(Switch)(({ theme }) => ({
  '& .MuiSwitch-switchBase.Mui-checked': {
    color: COLOR,
    '&:hover': {
      backgroundColor: alpha(COLOR, (theme as Theme).palette.action.hoverOpacity),
    },
  },
  '& .MuiSwitch-switchBase.Mui-checked + .MuiSwitch-track': {
    backgroundColor: COLOR,
  },
  '& .Mui-disabled': {
    '& .MuiSwitch-track': {
      backgroundColor: COLOR,
    },
    '& .MuiSwitch-thumb': {
      backgroundColor: COLOR,
    },
  },
}));

export default CustomSwitch;
