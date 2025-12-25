import { CircularProgress } from '@mui/material';
import s from '../styles/Loader.module.css';

export const Loader = () => (
  <div className={s.loader}>
    <CircularProgress size={100} />
  </div>
);
