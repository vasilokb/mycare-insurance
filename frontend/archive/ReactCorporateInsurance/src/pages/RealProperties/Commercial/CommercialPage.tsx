import { IPromoParams } from 'types/IPromoParams';
import { insuranceRoutes } from 'shared/utils/routes/insurance';
import { PageWithAnimation } from 'shared/ui/PageWithAnimation/PageWithAnimation';
import { PromoPageContainer } from 'shared/ui/PromoPageBlocks/PromoPageContainer/PromoPageContainer';
import { BreadcrumbsElement } from 'shared/ui/Breadcrumbs/BreadcrumbsElement';
import Promo from 'pages/FinancialRisks/Promo/components/Promo/Promo';
import { Information } from './components/Information/Information';
import { Conditions } from './components/Conditions/Conditions';
import { Questions } from './components/Questions/Questions';
import { RisksTabs } from 'pages/components/RiskTabs/RisksTabs';

const links = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Страхование коммерческой недвижимости', to: '' },
];

export const CommercialPage = () => {
  const promoParams: IPromoParams = {
    title: 'Страхование коммерческой недвижимости',
    options: [
      'Гибкая страховая сумма',
      'Наличие специальных программ',
      'Простая и доступная программа',
    ],
    pathRouter: insuranceRoutes.realProperties.commercial.form,
  };

  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <BreadcrumbsElement links={links} />
        <Promo {...promoParams} />
        <RisksTabs Information={Information} Conditions={Conditions} Questions={Questions} />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
