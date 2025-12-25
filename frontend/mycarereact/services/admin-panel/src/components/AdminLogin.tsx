import { SubmitHandler, useForm } from 'react-hook-form';
import { Button, Container, Typography } from '@mui/material';
import styles from './styles.module.css';
import EmailForm from 'shared/ui/EmailForm/EmailForm';
import PasswordForm from 'shared/ui/PasswordForm/PasswordForm';
import { FORMVALUEDEFAULT } from 'shared/constants/defaultValuesForAdminLogin';
import { IForm } from 'types/types';
import { useNavigate } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { lsKeys } from '@packages/shared/src/consts';
import { useAuthUser } from '@packages/shared/src/entities/user';
import { useLogInMutation } from '@packages/shared/src/entities/auth';
import { errorsUtils } from '@packages/shared/src/utils';

const AdminLogin = () => {
  const { handleSubmit, register, reset, formState, setError } = useForm<IForm>({
    mode: 'onChange',
    defaultValues: FORMVALUEDEFAULT,
  });
  const navigate = useNavigate();
  const [onLogin, { isLoading }] = useLogInMutation();
  const { onUpdateUser } = useAuthUser();

  const onSubmit: SubmitHandler<IForm> = async (data) => {
    //TODO: Временное решение пока нет эндпоинта с бэка
    try {
      const response = await onLogin({
        login: data.email,
        password: data.password,
      });

      errorsUtils.throwIfExist(response?.error);

      if (response?.data?.user && response?.data?.jwtToken) {
        onUpdateUser(response?.data.user, response?.data.userRole);

        localStorage.setItem(lsKeys.userId, response?.data?.user?.id);
        localStorage.setItem(lsKeys.jwt, response?.data?.jwtToken);
        localStorage.setItem('isAdminAuthenticated', 'true');

        navigate(adminPanelRoutes.adminPanel);
      }
    } catch (error) {
      const { message, status } = errorsUtils.getMsg(error);
      if (status === errorsUtils.statusList[401]) {
        setError('password', { type: 'manual', message });
      }
      if (status === errorsUtils.statusList[404]) {
        setError('email', { type: 'manual', message });
      }
      reset({ email: '', password: '' });
    }
  };
  //TODO: Заканчивается здесь
  return (
    <Container>
      <form className={styles.container} onSubmit={handleSubmit(onSubmit)}>
        <Typography component='h2' mb={2}>
          Вход в панель администратора
        </Typography>
        <EmailForm register={register} errors={formState.errors} />
        <PasswordForm register={register} errors={formState.errors} />
        <Button
          variant='contained'
          size='large'
          sx={{ width: '211px' }}
          type='submit'
          disabled={!formState.isValid || isLoading}
        >
          Войти
        </Button>
      </form>
    </Container>
  );
};

export default AdminLogin;
