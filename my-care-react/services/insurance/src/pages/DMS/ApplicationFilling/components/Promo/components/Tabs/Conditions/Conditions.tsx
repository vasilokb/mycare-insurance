import { Typography } from '@mui/material';
import styles from './Conditions.module.scss';

export const Conditions = () => {
  return (
    <div className={styles.conditions}>
      <Typography variant="h4" gutterBottom={true}>
        Основные условия
      </Typography>
      <dl className={styles.list}>
        <dt className={styles.word}>Возраст страхователя</dt>
        <dd className={styles.definition}>
          <strong> От 18 лет </strong>
        </dd>
        <dt className={styles.word}>Возраст застрахованных</dt>
        <dd className={styles.definition}>
          <strong>От 0 до 69 полных лет на дату начала действия договора</strong>
        </dd>
        <dt className={styles.word}>Страховое покрытие</dt>
        <dd className={styles.definition}>
          <p>
            Амбулаторно-поликлинические услуги — <strong>2 000 000 ₽</strong>{' '}
          </p>
          <p>
            Скорая помощь и экстренный стационар — <strong>3 000 000 ₽</strong>
          </p>
          <p>
            Стоматология — <strong>1 000 000 ₽</strong>
          </p>
        </dd>

        <dt className={styles.word}>Длительность страхового покрытия</dt>
        <dd className={styles.definition}>
          <strong>1 год</strong>
        </dd>

        <dt className={styles.word}>Где действует полис</dt>
        <dd className={styles.definition}>
          <strong>В населённом пункте, который вы выбрали при оформлении</strong>
        </dd>

        <dt className={styles.word}>Франшиза</dt>
        <dd className={styles.definition}>
          <strong>Франшиза</strong> – необходимость оплачивать % стоимости услуг, не покрываемых
          страховой компанией.
        </dd>
      </dl>
    </div>
  );
};
