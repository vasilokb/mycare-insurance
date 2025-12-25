import { FC, memo, ReactNode } from 'react';

import s from './BulletList.module.scss';

interface IProps {
  list: ReactNode[];
}

const BulletList: FC<IProps> = ({ list }) => {
  return (
    <ul className={s.list}>
      {list.map((item, inx) => (
        <li key={inx}>{item}</li>
      ))}
    </ul>
  );
};

export default memo(BulletList);
