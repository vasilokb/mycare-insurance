import styles from './styles.module.css';
import { Sidebar } from './components/Sidebar/Sidebar';
import { TСhildren } from 'pages/Contracts/types/types';

export const AdminPanel: React.FC<TСhildren> = ({ children }: TСhildren) => {
  return (
    <div className={styles.container}>
      <Sidebar />
      {children}
    </div>
  );
};
