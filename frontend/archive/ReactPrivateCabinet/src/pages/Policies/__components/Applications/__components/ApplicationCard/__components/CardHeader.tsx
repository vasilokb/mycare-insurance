import { Box, Tooltip, Typography } from '@mui/material';
import type { ReactNode } from 'react';
import InfoIcon from '@mui/icons-material/Info';
import { Link } from 'react-router-dom';

type Props = {
  children: ReactNode;
  applicationId: string;
};

export const CardHeader = ({ children, applicationId }: Props) => {
  return (
    <Tooltip
      title={<Typography sx={{ fontSize: '1rem' }}>Просмотр подробной информации</Typography>}
      describeChild={true}
      placement="bottom-end"
    >
      <Box
        component="header"
        sx={{
          bgcolor: 'primary.main',
          transition: 'background-color .1s ease-out',
          borderTopLeftRadius: '10px',
          borderTopRightRadius: '10px',
          padding: 1,
          cursor: 'pointer',
          ':hover': {
            bgcolor: 'primary.light',
          },
        }}
      >
        <Link to={applicationId} style={{ textDecoration: 'none' }}>
          <Typography
            variant="h4"
            color="#f8f4f8"
            display="flex"
            justifyContent="space-between"
            alignItems="center"
          >
            {children}
            <InfoIcon />
          </Typography>
        </Link>
      </Box>
    </Tooltip>
  );
};
