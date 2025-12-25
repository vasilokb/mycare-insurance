import { FC, ReactNode } from 'react';
import { Box, Grid } from '@mui/material';

import { AnimatedContainer } from 'ui';

interface IProps {
  bg?: 'paper' | 'box' | 'default';
  children: ReactNode;
}

const PageContainer: FC<IProps> = ({ children, bg = 'default' }) => {
  return (
    <Box
      sx={{
        maxWidth: '100vw',
        width: '100%',
        height: '100%',
        minHeight: '100vh',
        backgroundColor: `background.${bg}`,
      }}
    >
      <AnimatedContainer>
        <Box sx={{ mt: 5 }} />
        <Grid container direction='column' justifyContent='center' alignItems='center' gap={2}>
          {children}
        </Grid>
        <Box sx={{ mb: 5 }} />
      </AnimatedContainer>
    </Box>
  );
};

export default PageContainer;
