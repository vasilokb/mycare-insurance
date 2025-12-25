import { FC } from 'react';

import { PromoPageContainer } from 'shared/ui';
import { PageWithAnimation, Breadcrumbs } from '@packages/shared/src/components';

import { RisksTabs } from 'features/RiskTabs/RisksTabs';

import Promo, { IPromoProps } from 'widgets/Promo';

import { insuranceRoutes } from 'router/routes';

import { InformationCargo, QuestionsCargo, ConditionalCargo } from 'entities/cargo/components';

const links = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Страхование грузов', to: '' },
];

const promoParams: IPromoProps = {
  title: 'Страхование грузов',
  options: [
    '«My Care» осуществляет страхование рисков порчи (утраты, уничтожения) грузов при осуществлении грузоперевозок.',
    'Страхование рисков при грузоперевозках помогает предотвратить вероятность наступления банкротства, существенных' +
      ' имущественных и финансовых потерь для владельца груза. ',
    'Полис страхования грузов предназначен для комплексной защиты рисков, связанных с порчей (утратой,' +
      ' уничтожением) груза, независимо от способа его транспортировки, находящего во владении, пользовании, ' +
      'распоряжении страхователя ',
  ],
  pathRouter: insuranceRoutes.corporateRisk.insuranceCargo.form,
};

export const InsuranceCargoPage: FC = () => {
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <Breadcrumbs links={links} />
        <Promo {...promoParams} />
        <RisksTabs
          Information={InformationCargo}
          Conditions={ConditionalCargo}
          Questions={QuestionsCargo}
        />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
