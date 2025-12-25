import { Card, CardContent, Typography } from '@mui/material';
import styles from './styles.module.css';

interface BoldLabelProps {
  text: string;
}

// eslint-disable-next-line react/prop-types
const BoldLabel: React.FC<BoldLabelProps> = ({ text }) => {
  // eslint-disable-next-line react/prop-types
  const [label, value] = text.split(':');
  return (
    <Typography className={styles.columnItem}>
      <span style={{ fontWeight: 'bold' }}>{label}:</span>
      {value}
    </Typography>
  );
};

export const Requisites: React.FC = () => {
  return (
    <Card className={styles.card}>
      <CardContent>
        <Typography style={{ fontWeight: 'bold', marginBottom: '12px', textAlign: 'center' }}>
          Информация и реквизиты
        </Typography>
        <div className={styles.cardContent}>
          <div className={styles.column}>
            <BoldLabel text='Полное фирменное наименование: Страховая Компания «My Care»' />
            <BoldLabel text='Сокращенное фирменное наименование: CK «My Care»' />
            <BoldLabel text='Место нахождения: 115522, РФ, г. Москва, ул. Москворечье, д. 4' />
            <BoldLabel text='Почтовый адрес: 115522, РФ, г. Москва, ул. Москворечье, д. 4' />
            <BoldLabel text='Адрес электронной почты: mycare@mail.ru' />
            <BoldLabel text='Контактный телефон: +7(495) 232-32-23' />
          </div>
          <div className={styles.column}>
            <BoldLabel text='ИНН: 7710042323' />
            <BoldLabel text='КПП: 7731546934' />
            <BoldLabel text='Расчетный счет: 40701810600020936461 ПАО «Сбербанк России»' />
            <BoldLabel text='Корреспондентский счет: 30101810400000000333' />
            <BoldLabel text='БИК: 044525333' />
            <BoldLabel text='ОГРН: 1027700186333' />
          </div>
        </div>
      </CardContent>
    </Card>
  );
};
