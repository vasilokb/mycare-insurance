import { useEffect } from 'react';
import { useNavigate, Outlet } from 'react-router-dom';
import { lsKeys } from '@packages/shared/src/consts';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
//TODO | Подлежит переписыванию при появлении эндпоинта, сейчас проверка просто по токену авторизации в приват кабинет
export const ProtectedRoute = () => {
  const navigate = useNavigate();
  const token = localStorage.getItem(lsKeys.jwt);

  useEffect(() => {
    if (!token) {
      navigate(adminPanelRoutes.login);
    }
  }, [token, navigate]);

  return token ? <Outlet /> : null;
};
