import { useEffect } from 'react';
import { useNavigate, Outlet } from 'react-router-dom';
import { lsKeys } from '@packages/shared/src/consts';
import { workPanelRoutes } from '../shared/utils/routes/workPanel';
//TODO | Подлежит переписыванию при появлении эндпоинта, сейчас проверка просто по токену авторизации в приват кабинет
export const ProtectedRoute = () => {
  const navigate = useNavigate();
  const token = localStorage.getItem(lsKeys.jwt);

  useEffect(() => {
    if (!token) {
      navigate(workPanelRoutes.login);
    }
  }, [token, navigate]);

  return token ? <Outlet /> : null;
};
