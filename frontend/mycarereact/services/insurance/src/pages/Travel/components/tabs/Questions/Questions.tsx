import { Accordion, AccordionDetails, AccordionSummary, Typography } from '@mui/material';
import styles from './Questions.module.scss';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';

export const Questions = () => {
  return (
    <div className={styles.questions}>
      <Typography sx={{ marginBottom: '40px' }} variant='h4' gutterBottom={true}>
        Частые вопросы
      </Typography>
      <Accordion className={styles.accordion}>
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls='panel1-content'
          id='panel1-header'
        >
          <Typography variant='h6' gutterBottom={true}>
            Какие есть исключения из страхового покрытия?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            Основные исключения:
          </Typography>
          <ul className={styles.list}>
            <li className={styles.listElement}>
              случаи, произошедшие из-за того, что застрахованные были в состоянии алкогольного или
              наркотического опьянения
            </li>
            <li className={styles.listElement}>случаи, связанные с психическими заболеваниями</li>
            <li className={styles.listElement}>пластическая и восстановительная хирургия</li>
            <li className={styles.listElement}>протезирование</li>
          </ul>
          <Typography variant='body1' gutterBottom={true}>
            Полный список исключений можно найти в правилах страхования. Страхование от рисков,
            связанных с осложнением беременности, можно добавить в полис. В онлайн-калькуляторе это
            нужно сделать при выборе опций.
          </Typography>
        </AccordionDetails>
      </Accordion>
      <Accordion className={styles.accordion}>
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls='panel2-content'
          id='panel2-header'
        >
          <Typography variant='h6' gutterBottom={true}>
            Как оформить полис на несколько стран?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            Просто выберите в момент оформления те страны и регионы, которые вы планируете посетить.
          </Typography>
        </AccordionDetails>
      </Accordion>
      <Accordion className={styles.accordion}>
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls='panel3-content'
          id='panel3-header'
        >
          <Typography variant='h6' gutterBottom={true}>
            Могу ли я оформить полис, находясь в поездке?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            Да. Но события, которые произошли до даты начала страхования, не будут считаться
            страховыми случаями.
          </Typography>
        </AccordionDetails>
      </Accordion>
      <Accordion className={styles.accordion}>
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls='panel3-content'
          id='panel3-header'
        >
          <Typography variant='h6' gutterBottom={true}>
            Поездка не состоялась. Как аннулировать договор?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true} sx={{ mb: 2 }}>
            Жителям Москвы и Московской области нужно обратиться вордин из офисов компании в г.
            Москва. Жителям других регионов нужно обратиться в филиалы My Care в своих городах.
          </Typography>
          <Typography variant='body1' gutterBottom={true} sx={{ mb: 2 }}>
            Если вы не можете обратиться к нам в офис, до начала периода страхования пришлите заявку
            на возврат полиса на e-mail travel@mycare.ru.
          </Typography>
          <Typography variant='body1' gutterBottom={true}>
            Если полис был оформлен туристическим оператором, необходимо обратиться к туристическому
            оператору.
          </Typography>
        </AccordionDetails>
      </Accordion>
      <Accordion className={styles.accordion}>
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls='panel3-content'
          id='panel3-header'
        >
          <Typography variant='h6' gutterBottom={true}>
            Что делать при наступлении страхового случая?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            <ul className={styles.list}>
              <li className={styles.listElement}>
                Свяжитесь с сервисным центром любым удобным способом
              </li>
              <li className={styles.listElement}>
                Оператор проконсультирует и подберет для вас медицинское учреждение
              </li>
              <li className={styles.listElement}>
                Если у вас были какие-либо расходы, в течение 30 дней после поездки предоставьте
                необходимые документы на сайте My Care (Личный кабинет - Мои полисы - страховые
                полисы - заявление на выплату) или в офис компании
              </li>
              <li className={styles.listElement}>Ожидайте решения о страховой выплате</li>
            </ul>
          </Typography>
        </AccordionDetails>
      </Accordion>
    </div>
  );
};
