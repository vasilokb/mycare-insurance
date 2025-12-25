import { FC } from 'react';

import { TTabRoute } from 'shared/routes';
import { ITabProps } from 'shared/ui';

import { getServicesTabs } from 'shared/utils/getServicesTabs';
import WaysBlockList from './WaysBlockList';

interface IProps {
  additionalTabs?: ITabProps[];
  route?: TTabRoute;
  params?: string;
  onCategoryChange?: (category: 'auto' | 'dms' | 'property' | 'travel' | 'risk') => void;
  activeCategory?: string; // Добавляем prop для активного таба
}

const ServicesTabs: FC<IProps> = ({
  route = 'policies',
  additionalTabs = [],
  params,
  onCategoryChange,
  activeCategory, // Используем активный таб
}) => {
  const tabs = getServicesTabs(route, params, additionalTabs);

  return (
    <WaysBlockList
      tabs={tabs}
      onCategoryChange={onCategoryChange}
      activeCategory={activeCategory}
    />
  );
};

export default ServicesTabs;
