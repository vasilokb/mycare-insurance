import { createRoot } from 'react-dom/client';
import { RouterProvider } from 'react-router-dom';
import { router } from 'router/routerConfig';
import 'global.scss';

const root = createRoot(document.getElementById('root'));
root.render(<RouterProvider router={router} />);
