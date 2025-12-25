import { PageWithAnimation } from 'shared/ui/PageWithAnimation/PageWithAnimation';
import { PromoPageContainer } from 'shared/ui/PromoPageBlocks/PromoPageContainer/PromoPageContainer';
import { BreadcrumbsElement } from 'shared/ui/Breadcrumbs/BreadcrumbsElement';
import { IPromoParams } from 'types/IPromoParams';
import Promo from 'pages/FinancialRisks/Promo/components/Promo/Promo';
import { insuranceRoutes } from 'shared/utils/routes/insurance';
import { RisksTabs } from 'pages/components/RiskTabs/RisksTabs';

import { InformationCargo } from 'pages/CorporateRisks/InsuranceCargo/components/InformationCargo';
import { QuestionsCargo } from 'pages/CorporateRisks/InsuranceCargo/components/QuestionsCargo';
import { ConditionalCargo } from 'pages/CorporateRisks/InsuranceCargo/components/ConditionalCargo';

const links = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Страхование грузов', to: '' },
];

export const InsuranceCargoMainPage = () => {
  const promoParams: IPromoParams = {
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
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <BreadcrumbsElement links={links} />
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
