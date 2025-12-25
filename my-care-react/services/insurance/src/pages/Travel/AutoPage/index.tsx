import { PageWithAnimation } from 'shared/ui/PageWithAnimation';
import { PromoPageContainer } from 'shared/ui/PromoPageBlocks/PromoPageContainer/PromoPageContainer';
import { PromoHero } from 'shared/ui/PromoPageBlocks/PromoHero';
import { PromoTabs } from 'shared/ui/PromoPageBlocks/PromoTabs';
import { InformationAuto } from 'pages/Travel/AutoPage/components/InformationAuto/InformationAuto';
import { ConditionsAuto } from 'pages/Travel/AutoPage/components/ConditionsAuto/ConditionsAuto';
import { QuestionsAuto } from 'pages/Travel/AutoPage/components/QuestionsAuto/QuestionsAuto';
import img from '/public/images/carInsurance.png';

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

export const AutoPage = () => {
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <PromoHero title="Страхование авто" benefits={promoListData} backgroundPath={img} />
        <PromoTabs
          Information={InformationAuto}
          Conditions={ConditionsAuto}
          Questions={QuestionsAuto}
        />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
