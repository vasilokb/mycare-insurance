import { Button, Grid, Theme, useTheme } from '@mui/material';
import { Dispatch, FC, memo, SetStateAction } from 'react';

interface IProps {
  setPrivateClient: Dispatch<SetStateAction<boolean>>;
  isPrivateClient: boolean;
  direction?: 'row' | 'column';
}

const buttonStyle = {
  fontSize: '16px',
  textTransform: 'none',
  border: '1px solid transparent',
  borderRadius: '16px',
};

const getStyles = (condition: boolean, theme: Theme) => ({
  backgroundColor: condition ? 'background.paper' : 'transparent',
  boxShadow: condition ? '0 10px 20px -9px rgba(0, 0, 0, 0.2)' : 'none',
  border: `1px solid transparent`,
  ':hover': {
    border: `1px solid  ${theme.palette.primary.main}`,
  },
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
