import { FC, Fragment } from 'react';
import { NavLinksData } from 'shared/const';
import { DrawerNavItem } from '../DrawerNavItem/DrawerNavItem';
import styles from './DrawerNavList.module.scss';

interface Props {
  navLinksData: NavLinksData;
}

export const DrawerNavList: FC<Props> = ({ navLinksData }) => {
  return (
    <nav className={styles.drawerNav}>
      {navLinksData.map((elem) => {
        const objForOneItemElem = elem.options
          ? elem.options
          : { title: elem.title, options: elem.path };
        return (
          <Fragment key={elem.title}>
            <DrawerNavItem
              key={elem.title}
              title={elem.title}
              options={elem.options ?? objForOneItemElem}
            />
          </Fragment>
        );
      })}
    </nav>
  );
};
