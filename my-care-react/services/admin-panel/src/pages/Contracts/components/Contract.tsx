import { Box, Button, Typography } from '@mui/material';

export const Contract = () => {
  const hanleClickSend = () => {
    //TODO Оформить договор и отправить клиенту
  };
  const hanleClickEdit = () => {
    //TODO редактировать договор
  };
  return (
    <Box
      width="100%"
      display="flex"
      flexDirection="column"
      justifyContent="space-between"
      alignItems="center"
      minHeight="1000px"
    >
      <Typography variant="h6" sx={{ marginTop: '20px' }}>
        Номер договора
      </Typography>
      <Typography>Text договора </Typography>
      <Box>
        <Button
          onClick={hanleClickEdit}
          variant="outlined"
          sx={{ marginBottom: '20px', marginRight: '100px', width: '201px', height: '50px' }}
        >
          Редактировать
        </Button>
        <Button
          onClick={hanleClickSend}
          variant="outlined"
          sx={{ marginBottom: '20px', width: '201px', height: '50px' }}
        >
          Оформить договор и отправить клиенту
        </Button>
      </Box>
    </Box>
  );
};
