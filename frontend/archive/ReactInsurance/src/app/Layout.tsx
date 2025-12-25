import { Outlet, Link } from 'react-router-dom';
import styles from './Layout.module.scss';
import { insuranceRoutes } from 'utils/routes/insurance';

export const Layout = () => {
  return (
    <div className={styles.layout}>
      <div className={styles['container']}>
        <p className={styles['link-block']}>Main insurance</p>
        <p className="flex items-center justify-between bg-slate-900 p-5 text-white">test</p>

        <p className={styles['link-block']}>
          <Link className={styles['link']} to={insuranceRoutes.house}>
            house
          </Link>
          <Link className={styles['link']} to={insuranceRoutes.auto}>
            auto
          </Link>
        </p>
      </div>
      <main className={styles.main}>
        <Outlet />
      </main>
    </div>
  );
};
