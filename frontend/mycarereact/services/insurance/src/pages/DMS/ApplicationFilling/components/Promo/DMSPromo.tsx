import img from 'images/DMSHero.webp';
import { HowUsePolicy } from 'pages/Travel/components/HowUsePolicy';
import { PageWithAnimation } from 'shared/ui/PageWithAnimation';
import { HowApply } from 'shared/ui/PromoPageBlocks/HowApply/HowApply';
import { PromoHero } from 'shared/ui/PromoPageBlocks/PromoHero';
import { PromoPageContainer } from 'shared/ui/PromoPageBlocks/PromoPageContainer/PromoPageContainer';
import { PromoTabs } from 'shared/ui/PromoPageBlocks/PromoTabs';
import { PolicyIncludes } from './components/PolicyIncludes/PolicyIncludes';
import { Accident } from './components/Tabs/Accident';
import { Conditions } from './components/Tabs/Conditions';
import { Information } from './components/Tabs/Information';
import { Questions } from './components/Tabs/Questions';
import { FC } from 'react';

const promoListData = [
  {
    text: 'Экономьте от 70 до 100%',
  },
  {
    text: 'Более 5000 клиник по всей России',
  },
  {
    text: 'Круглосуточная запись в клиники',
  },
  {
    text: 'Оплата в рассрочку',
  },
];

export const DMSPromo: FC = () => {
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <PromoHero
          title='Добровольное медицинское страхование'
          benefits={promoListData}
          backgroundPath={img}
        />
        <PromoTabs
          Information={Information}
          Conditions={Conditions}
          Questions={Questions}
          Accident={Accident}
        />
        <HowApply />
        <PolicyIncludes />
        <HowUsePolicy />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
