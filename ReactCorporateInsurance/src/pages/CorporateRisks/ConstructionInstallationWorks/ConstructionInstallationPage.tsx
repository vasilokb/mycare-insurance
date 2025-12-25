import { PageWithAnimation } from 'shared/ui/PageWithAnimation/PageWithAnimation';
import { PromoPageContainer } from 'shared/ui/PromoPageBlocks/PromoPageContainer/PromoPageContainer';
import { BreadcrumbsElement } from 'shared/ui/Breadcrumbs/BreadcrumbsElement';
import { IPromoParams } from 'types/IPromoParams';
import Promo from 'pages/FinancialRisks/Promo/components/Promo/Promo';
import { insuranceRoutes } from 'shared/utils/routes/insurance';
import { RisksTabs } from 'pages/components/RiskTabs/RisksTabs';
import { InformationConstructionsInstallationWorks } from 'pages/CorporateRisks/ConstructionInstallationWorks/components/InformationConstructionInstallationWork';
import { QuestionsConstructionsInstallationWorks } from 'pages/CorporateRisks/ConstructionInstallationWorks/components/QuestionsConstructionsInstallationWork';
import { ConditionsConstructionInstallationWorks } from 'pages/CorporateRisks/ConstructionInstallationWorks/components/ConditionsConstructionInstallationWork';

const links = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Строительно-монтажные работы', to: '' },
];

export const ConstructionInstallationPage = () => {
  const promoParams: IPromoParams = {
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
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <BreadcrumbsElement links={links} />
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
