import { FC, memo } from 'react';
import { StepIconProps } from '@mui/material/StepIcon';
import { Box, CircularProgress, Typography } from '@mui/material';

import s from './SignupStepItem.module.scss';

const SignupStepItem: FC<StepIconProps> = ({ completed, active, icon }) => {
  return (
    <Box className={s.container}>
      <Box className={s.circleContainer}>
        <CircularProgress
          value={100}
          sx={{ color: '#9C9BA0' }}
          className={s.circle}
          size={50}
          variant="determinate"
        />
        <CircularProgress
          value={completed ? 100 : active ? 50 : 0}
          size={50}
          variant="determinate"
        />
      </Box>
      <Box className={s.label}>
        <Typography variant="h6" color="text.primary">
          {icon}
        </Typography>
      </Box>
    </Box>
  );
};

export default memo(SignupStepItem);
