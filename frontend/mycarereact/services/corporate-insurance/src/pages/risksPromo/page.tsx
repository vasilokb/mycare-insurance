import { FC } from 'react';
import { insuranceRoutes } from 'router/routes';

import { PageWithAnimation, PromoPageContainer } from 'shared/ui';
import { Breadcrumbs } from '@packages/shared/src/components';

import { PolicyIncludes, Tabs, HowUsePolicy, HowApply } from 'entities/financialRisks/components';

import Promo, { IPromoProps } from 'widgets/Promo';

const links = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Финансовые риски', to: '' },
];

const promoParams: IPromoProps = {
  title: 'Финансовые риски',
  options: [
    'Экономьте от 70 до 100%',
    'Надежная защита от возможных финансовых потерь',
    'Страхование торговых (коммерческих) кредитов',
    'Различные виды страхования финансовых рисков',
  ],
  pathRouter: insuranceRoutes.risks.form,
};

export const FinancialRisksPromoPage: FC = () => {
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <Breadcrumbs links={links} />
        <Promo {...promoParams} />
        <Tabs />
        <HowApply />
        <PolicyIncludes />
        <HowUsePolicy />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
