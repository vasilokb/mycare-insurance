import { PageWithAnimation } from 'shared/ui/PageWithAnimation';
import { PromoHero } from 'shared/ui/PromoPageBlocks/PromoHero';
import { PromoPageContainer } from 'shared/ui/PromoPageBlocks/PromoPageContainer/PromoPageContainer';
import img from '/public/images/carInsurance.png';
import { PromoTabs } from 'shared/ui/PromoPageBlocks/PromoTabs';
import { InformationAviation } from './components/InformationAviation/InformationAviation';
import { ConditionsAviation } from './components/ConditionsAviation/ConditionsAviation';
import { QuestionsAviation } from './components/QuestionsAviation/QuestionsAviation';
import './index.scss';

export const Aviation = () => {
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

  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <PromoHero title='Страхование авиация' benefits={promoListData} backgroundPath={img} />
        <PromoTabs
          Information={InformationAviation}
          Conditions={ConditionsAviation}
          Questions={QuestionsAviation}
        />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
