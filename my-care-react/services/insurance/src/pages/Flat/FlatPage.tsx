import { PageWithAnimation } from 'shared/ui/PageWithAnimation';
import { PromoHero } from 'shared/ui/PromoPageBlocks/PromoHero';
import { PromoPageContainer } from 'shared/ui/PromoPageBlocks/PromoPageContainer/PromoPageContainer';
import { PromoTabs } from 'shared/ui/PromoPageBlocks/PromoTabs';
import { ConditionsFlat } from './components/ConditionsFlat/ConditionsFlat';
import { InformationFlat } from './components/InformationFlat/InformationFlat';
import { QuestionsFlat } from './components/QuestionsFlat/QuestionsFlat';
import img from '/public/images/includes.webp';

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

export const FlatPage = () => {
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <PromoHero title="Страхование квартиры" benefits={promoListData} backgroundPath={img} />
        <PromoTabs
          Information={InformationFlat}
          Conditions={ConditionsFlat}
          Questions={QuestionsFlat}
        />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
