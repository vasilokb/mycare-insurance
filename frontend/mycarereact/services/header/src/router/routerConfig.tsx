import App from 'app/App';
import { createBrowserRouter } from 'react-router-dom';

export const routes = [
  {
    path: '/',
    Component: App,
  },
];

export const router = createBrowserRouter(routes);

export default routes;
