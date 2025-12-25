import { SubmitHandler, useForm } from 'react-hook-form';
import { FORMVALUEDEFAULT } from '../../../shared/constants/defaultValuesForWorkPanelLogin';
import { IForm } from '../../../types/types';
import { useNavigate } from 'react-router-dom';
import { workPanelRoutes } from '../../../shared/utils/routes/workPanel';
import { lsKeys } from '@packages/shared/src/consts';
import { useAuthUser } from '@packages/shared/src/entities/user';
import { useLogInMutation } from '@packages/shared/src/entities/auth';
import { errorsUtils } from '@packages/shared/src/utils';
import { WorkPanelLoginForm } from '../ui/WorkPanelLoginForm/WorkPanelLoginForm';

const WorkPanelLogin = () => {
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

        navigate(workPanelRoutes.workPanel);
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

  return (
    <WorkPanelLoginForm
      register={register}
      errors={formState.errors}
      onSubmit={handleSubmit(onSubmit)}
      isLoading={isLoading}
      isValid={formState.isValid}
    />
  );
};

export default WorkPanelLogin;
