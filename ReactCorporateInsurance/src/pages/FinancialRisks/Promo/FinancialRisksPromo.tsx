import { BreadcrumbsElement } from 'shared/ui/Breadcrumbs/BreadcrumbsElement';
import { PolicyIncludes } from './components/PolicyIncludes/PolicyIncludes';
import { IPromoParams } from 'types/IPromoParams';
import Promo from './components/Promo/Promo';
import { TabsElem } from './components/Tabs/TabsElem';
import { PageWithAnimation } from 'shared/ui/PageWithAnimation/PageWithAnimation';
import { PromoPageContainer } from 'shared/ui/PromoPageBlocks/PromoPageContainer/PromoPageContainer';
import { HowApply } from 'shared/ui/PromoPageBlocks/HowApply/HowApply';
import { HowUsePolicy } from './components/HowUsePolicy/HowUsePolicy';
import { insuranceRoutes } from 'shared/utils/routes/insurance';

const links = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Финансовые риски', to: '' },
];
const tabsElem = {
  tabsTitle: ['Информация', 'Условия', 'Частые вопросы', 'Страховой случай'],
};

export const FinancialRisksPromo = () => {
  const promoParams: IPromoParams = {
    title: 'Финансовые риски',
    options: [
      'Экономьте от 70 до 100%',
      'Надежная защита от возможных финансовых потерь',
      'Страхование торговых (коммерческих) кредитов',
      'Различные виды страхования финансовых рисков',
    ],
    pathRouter: insuranceRoutes.risks.form,
  };
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <BreadcrumbsElement links={links} />
        <Promo {...promoParams} />
        <TabsElem tabsElem={tabsElem} />
        <HowApply />
        <PolicyIncludes />
        <HowUsePolicy />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
