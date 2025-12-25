import { styled } from '@mui/material/styles';
import StepConnector, { stepConnectorClasses } from '@mui/material/StepConnector';

export const SignupStepConnector = styled(StepConnector)(({ theme }) => ({
  [`&.${stepConnectorClasses.horizontal}`]: {
    [`&.${stepConnectorClasses.root}`]: {
      position: 'absolute',
      left: 'calc(-50% + 20px)',
      right: 'calc(50% + 20px)',
      top: 22,
    },
  },

  [`&.${stepConnectorClasses.active}`]: {
    [`& .${stepConnectorClasses.line}`]: {
      backgroundImage: `linear-gradient(95deg,${theme.palette.primary.main} 0%,${theme.palette.text.disabled} 100%)`,
    },
  },
  [`.${stepConnectorClasses.completed}`]: {
    [`& .${stepConnectorClasses.horizontal}`]: {
      [`& .${stepConnectorClasses.line}`]: {
        backgroundColor: theme.palette.primary.main,
      },
    },
  },
  [`& .${stepConnectorClasses.line}`]: {
    height: 3,
    border: 0,
    marginLeft: '12px',
    marginRight: '12px',
    borderRadius: 8,
    backgroundColor: theme.palette.text.disabled,
    [theme.breakpoints.down('sm')]: { display: 'none' },
  },
}));
