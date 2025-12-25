import { PageWithAnimation } from 'shared/ui/PageWithAnimation';
import { PromoPageContainer } from 'shared/ui/PromoPageBlocks/PromoPageContainer/PromoPageContainer';
import { PromoHero } from 'shared/ui/PromoPageBlocks/PromoHero';
import { PromoTabs } from 'shared/ui/PromoPageBlocks/PromoTabs';
import { InformationHouse } from './components/InformationHouse/InformationHouse';
import { ConditionsHouse } from './components/ConditionsHouse/ConditionsHouse';
import { QuestionsHouse } from './components/QuestionsHouse/QuestionsHouse';
import img from '/public/images/usePolicy.webp';
import { FC } from 'react';

const promoListData = [
  {
    text: 'Лучшее вложение для вас',
  },
  {
    text: 'Легко оформить',
  },
  {
    text: 'Оптимальная защита',
  },
  {
    text: 'На все случаи жизни',
  },
];

console.log('Insurence house module');

export const House: FC = () => {
  console.log('ya house');
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <PromoHero title='Страхование дома' benefits={promoListData} backgroundPath={img} />
        <PromoTabs
          Information={InformationHouse}
          Conditions={ConditionsHouse}
          Questions={QuestionsHouse}
        />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
