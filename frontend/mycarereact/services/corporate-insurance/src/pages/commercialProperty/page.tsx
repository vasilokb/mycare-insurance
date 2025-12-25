import { FC } from 'react';

import { insuranceRoutes } from 'router/routes';

import { PromoPageContainer } from 'shared/ui';
import { Breadcrumbs, PageWithAnimation } from '@packages/shared/src/components';
import { RisksTabs } from 'features/RiskTabs/RisksTabs';

import {
  ComercialPropertyConditions,
  ComercialPropertyInformation,
  ComercialPropertyQuestions,
} from 'entities/commercialProperty/components';

import Promo, { IPromoProps } from 'widgets/Promo';

const links = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Страхование коммерческой недвижимости', to: '' },
];
const promoParams: IPromoProps = {
  title: 'Страхование коммерческой недвижимости',
  options: [
    'Гибкая страховая сумма',
    'Наличие специальных программ',
    'Простая и доступная программа',
  ],
  pathRouter: insuranceRoutes.realProperties.commercial.form,
};

export const CommercialPropertyPage: FC = () => {
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <Breadcrumbs links={links} />
        <Promo {...promoParams} />
        <RisksTabs
          Information={ComercialPropertyInformation}
          Conditions={ComercialPropertyConditions}
          Questions={ComercialPropertyQuestions}
        />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
