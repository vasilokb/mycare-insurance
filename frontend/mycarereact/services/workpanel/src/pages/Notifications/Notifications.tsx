import { Box, Typography } from '@mui/material';

const Notifications = () => (
  <Box>
    <Typography variant='h4'>Уведомления</Typography>
    <Typography sx={{ mt: 2 }} color='text.secondary'>
      Здесь будут ваши уведомления и системные сообщения.
    </Typography>
  </Box>
);

export default Notifications;
