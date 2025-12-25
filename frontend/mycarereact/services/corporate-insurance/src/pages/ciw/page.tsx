import { FC } from 'react';

import { insuranceRoutes } from 'router/routes';

import { PromoPageContainer } from 'shared/ui';
import { RisksTabs } from 'features/RiskTabs/RisksTabs';
import { PageWithAnimation, Breadcrumbs } from '@packages/shared/src/components';

import {
  InformationConstructionsInstallationWorks,
  QuestionsConstructionsInstallationWorks,
  ConditionsConstructionInstallationWorks,
} from 'entities/ciw/components';

import Promo, { IPromoProps } from 'widgets/Promo';

const links = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Строительно-монтажные работы', to: '' },
];

const promoParams: IPromoProps = {
  title: 'Страхование строительно-монтажных работ',
  options: [
    '«My Care» осуществляет страхование строительно-монтажных работ и ответственности при проведении работ,\n' +
      'связанных со строительством на разных объектах.',
    'Страхование строительных рисков и гражданской ответственности помогает\n' +
      'предотвратить вероятность наступления банкротства, существенных имущественных и финансовых потерь при\n' +
      'проведении строительно-монтажных работ.',
    'Полис строительно-монтажного страхования предназначен для комплексной защиты рисков,\n' +
      'связанных со строительством, ремонтом, реконструкцией зданий и сооружений, а также с монтажом, инсталляцией,\n' +
      'модернизацией оборудования и установок, включая проведение испытаний, пуско-наладочных работ и работ по приемке и вводу в эксплуатацию этих объектов.',
    'Перед заключением договора мы проведём риск-аудит, поможем выявить основные риски и дадим рекомендации по их минимизации.',
  ],
  pathRouter: insuranceRoutes.corporateRisk.constructionInstallationWork.form,
};

export const ConstructionInstallationPage: FC = () => {
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <Breadcrumbs links={links} />
        <Promo {...promoParams} />
        <RisksTabs
          Information={InformationConstructionsInstallationWorks}
          Conditions={ConditionsConstructionInstallationWorks}
          Questions={QuestionsConstructionsInstallationWorks}
        />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
