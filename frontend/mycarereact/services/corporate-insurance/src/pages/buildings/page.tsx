import { FC } from 'react';

import { insuranceRoutes } from 'router/routes';

import { PromoPageContainer } from 'shared/ui';
import { Breadcrumbs, PageWithAnimation } from '@packages/shared/src/components';

import Promo, { IPromoProps } from 'widgets/Promo';

const links = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Страхование зданий', to: '' },
];

const promoParams: IPromoProps = {
  title: 'Страхование зданий',
  options: ['«My Care» осуществляет страхование зданий'],
  pathRouter: insuranceRoutes.realProperties.buildings.form,
};

export const InsuranceBuildings: FC = () => {
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <Breadcrumbs links={links} />
        <Promo {...promoParams} />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
