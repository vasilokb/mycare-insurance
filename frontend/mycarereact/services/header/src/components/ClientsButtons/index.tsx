import { Button, Grid, Theme, useTheme } from '@mui/material';
import { Dispatch, FC, memo, SetStateAction } from 'react';

interface IProps {
  setPrivateClient: Dispatch<SetStateAction<boolean>>;
  isPrivateClient: boolean;
  direction?: 'row' | 'column';
}

const buttonStyle = {
  fontFamily: 'Inter',
  fontSize: '14px',
  fontWeight: '400',
  textTransform: 'none',
  borderRadius: 0,
  padding: '16px 33px',
  color: 'text.header_color',
};

const getStyles = (condition: boolean, theme: Theme) => ({
  // border: `1px solid transparent`,
  // Добавляем нижнюю границу, если кнопка неактивна (condition === false)
  color: 'text.header_color',
  borderBottom: condition ? `2px solid ${theme.palette.primary.main}` : 'none',
  // ':hover': {
  //   border: `1px solid ${theme.palette.primary.main}`,
  //   // Убираем нижнюю границу при наведении, если она была
  //   borderBottom: `1px solid ${theme.palette.primary.main}`,
  // },
});

const ClientsButtons: FC<IProps> = ({ isPrivateClient, setPrivateClient, direction = 'row' }) => {
  const theme = useTheme();

  const onClickPrivateClient = () => {
    setPrivateClient(true);
  };

  const onClickCorporateClient = () => {
    setPrivateClient(false);
  };

  return (
    <Grid container flexDirection={direction} gap={1}>
      <Button
        onClick={onClickPrivateClient}
        sx={{
          ...buttonStyle,
          ...getStyles(isPrivateClient, theme),
        }}
      >
        Частным клиентам
      </Button>
      <Button
        onClick={onClickCorporateClient}
        sx={{
          ...buttonStyle,
          ...getStyles(!isPrivateClient, theme),
        }}
      >
        Корпоративным клиентам
      </Button>
    </Grid>
  );
};

export default memo(ClientsButtons);
