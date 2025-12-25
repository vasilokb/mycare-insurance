import { FC, useState } from 'react';
import { useLocation, useNavigate } from 'react-router-dom';
import { Box } from '@mui/material';

import { Toggle } from 'ui';
import { authRoutes } from 'router/routes';

interface IOptions {
  label: string;
  value: string;
}

const options: IOptions[] = [
  { label: 'Вход', value: authRoutes.login },
  { label: 'Регистрация', value: authRoutes.auth },
];

const AuthTypeToggle: FC = () => {
  const navigate = useNavigate();
  const location = useLocation();

  const [activeType, setActiveType] = useState(
    location.pathname.includes(authRoutes.login) ? authRoutes.login : authRoutes.auth
  );

  const onChangeAuthType = (type: string) => {
    navigate(type);
    setActiveType(type);
  };

  return (
    <Box
      sx={{
        backgroundColor: 'background.secondary',
        borderRadius: '12px',
        padding: '4px',
        width: 310,
      }}
    >
      <Toggle
        sx={{ width: '50%' }}
        options={options}
        setValue={onChangeAuthType}
        value={activeType}
      />
    </Box>
  );
};

export default AuthTypeToggle;
