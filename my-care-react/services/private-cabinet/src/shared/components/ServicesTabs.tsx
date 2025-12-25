import { FC } from 'react';

import { TTabRoute } from 'shared/routes';
import { ITabProps } from 'shared/ui';

import { getServicesTabs } from 'shared/utils/getServicesTabs';
import WaysBlockList from './WaysBlockList';

interface IProps {
  additionalTabs?: ITabProps[];
  route?: TTabRoute;
  params?: string;
}

const ServicesTabs: FC<IProps> = ({ route = 'policies', additionalTabs = [], params }) => {
  const tabs = getServicesTabs(route, params, additionalTabs);

  return <WaysBlockList tabs={tabs} />;
};
export default ServicesTabs;
