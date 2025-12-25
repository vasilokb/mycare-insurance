import { IPromoParams } from 'types/IPromoParams';
import { insuranceRoutes } from 'shared/utils/routes/insurance';
import { PageWithAnimation } from 'shared/ui/PageWithAnimation/PageWithAnimation';
import { PromoPageContainer } from 'shared/ui/PromoPageBlocks/PromoPageContainer/PromoPageContainer';
import { BreadcrumbsElement } from 'shared/ui/Breadcrumbs/BreadcrumbsElement';
import Promo from 'pages/FinancialRisks/Promo/components/Promo/Promo';

const links = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Страхование зданий', to: '' },
];

export const InsuranceBuildings = () => {
  const promoParams: IPromoParams = {
    title: 'Страхование зданий',
    options: ['«My Care» осуществляет страхование зданий'],
    pathRouter: insuranceRoutes.realProperties.buildings.form,
  };

  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <BreadcrumbsElement links={links} />
        <Promo {...promoParams} />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
