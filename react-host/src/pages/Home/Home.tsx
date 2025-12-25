import { Slider } from './Slider/Slider';
import { Advantages } from './Advantages/Advantages';
import { Faq } from './FAQ/FAQ';
import { NewsMain } from './NewsMain/NewsMain';
import styles from './Home.module.scss';
import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';
import { TypesOfInsurance } from './TypesOfInsurance/TypesOfInsurance';

const Home = () => {
  return (
    <PageWithAnimation>
      <div className={styles.container}>
        <Slider />
        <TypesOfInsurance />
        <Advantages />
        <NewsMain />
        <Faq typeFaqs={['dms', 'travel', 'risk', 'properties']} />
      </div>
    </PageWithAnimation>
  );
};

export default Home;
