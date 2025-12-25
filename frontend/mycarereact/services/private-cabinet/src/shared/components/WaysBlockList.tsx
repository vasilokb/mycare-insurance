import { Grid } from '@mui/material';
import { FC, memo } from 'react';

import { ITabProps, TabItem } from 'shared/ui';

interface IProps {
  tabs?: ITabProps[];
  onCategoryChange?: (category: string) => void;
  activeCategory?: string; // Принимаем активный таб
}

const WaysBlockList: FC<IProps> = ({ tabs = [], onCategoryChange, activeCategory }) => {
  const handleClick = (tab: ITabProps) => {
    const parts = tab.to.split('/');
    const category = parts[parts.length - 1];
    onCategoryChange?.(category);
  };

  return (
    <Grid container flexWrap='wrap' gap={2}>
      {tabs.map((tab) => {
        const isActive = activeCategory === tab.to.split('/').pop(); // Проверяем активность

        return (
          <div key={tab.to} onClick={() => handleClick(tab)}>
            <TabItem {...tab} to='#' isActive={isActive} /> {/* Передаем isActive в TabItem */}
          </div>
        );
      })}
    </Grid>
  );
};

export default memo(WaysBlockList);
