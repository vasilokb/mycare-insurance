import { PageWithAnimation } from 'shared/ui/PageWithAnimation';
import { PromoHero } from 'shared/ui/PromoPageBlocks/PromoHero';
import { PromoPageContainer } from 'shared/ui/PromoPageBlocks/PromoPageContainer/PromoPageContainer';
import { PromoTabs } from 'shared/ui/PromoPageBlocks/PromoTabs';
import { Information } from './components/tabs/Information';
import { Conditions } from './components/tabs/Conditions';
import { Questions } from './components/tabs/Questions';
import img from 'images/TravelHero.png';

const promoListData = [
  {
    text: 'Экономьте от 70 до 100%',
  },
  {
    text: 'Уехали в Турцию',
  },
  {
    text: 'Что-нибудь крутое про путешествия',
  },
  {
    text: 'Оплата в рассрочку',
  },
];

export const TravelPromo = () => {
  return (
    <PageWithAnimation>
      <PromoPageContainer>
        <PromoHero
          title='Страхование Путешественников'
          benefits={promoListData}
          backgroundPath={img}
        />
        <PromoTabs Information={Information} Conditions={Conditions} Questions={Questions} />
      </PromoPageContainer>
    </PageWithAnimation>
  );
};
