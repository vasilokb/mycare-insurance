import { Accordion, AccordionDetails, AccordionSummary, Typography } from '@mui/material';
import styles from './Questions.module.scss';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';

export const QuestionsAviation = () => {
  return (
    <div className={styles.questions}>
      <Typography sx={{ marginBottom: '40px' }} variant="h4" gutterBottom={true}>
        Частые вопросы
      </Typography>
      <Accordion className={styles.accordion}>
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls="panel1-content"
          id="panel1-header"
        >
          <Typography variant="h6" gutterBottom={true}>
            Какие есть исключения из страхового покрытия?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant="body1" gutterBottom={true}>
            Основные исключения:
          </Typography>
          <ul className={styles.list}>
            <li className={styles.listElement}>
              Случаи, произошедшие из-за того, что застрахованные были в состоянии алкогольного или
              наркотического опьянения.
            </li>
            <li className={styles.listElement}>Возраст и тип судна.</li>
            <li className={styles.listElement}>Техническое состояние. </li>
            <li className={styles.listElement}>Неполная документация.</li>
          </ul>
          <Typography variant="body1" gutterBottom={true}>
            Полный список исключений можно найти в правилах страхования.
          </Typography>
        </AccordionDetails>
      </Accordion>
      <Accordion className={styles.accordion}>
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls="panel2-content"
          id="panel2-header"
        >
          <Typography variant="h6" gutterBottom={true}>
            Как я могу получить консультацию по страхованию авиации?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant="body1" gutterBottom={true}>
            Вы можете связаться со страховой компанией по телефону, электронной почте или через
            сайт.
          </Typography>
        </AccordionDetails>
      </Accordion>
      <Accordion className={styles.accordion}>
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls="panel3-content"
          id="panel3-header"
        >
          <Typography variant="h6" gutterBottom={true}>
            Какие преимущества у страхования авиации?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant="body1" gutterBottom={true}>
            Страхование авиации обеспечивает финансовую защиту в случае непредвиденных событий.
          </Typography>
        </AccordionDetails>
      </Accordion>
      <Accordion className={styles.accordion}>
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls="panel3-content"
          id="panel3-header"
        >
          <Typography variant="h6" gutterBottom={true}>
            Что делать при наступлении страхового случая?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant="body1" gutterBottom={true}>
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
                полисы - заявление на выплату) или в офис компании.
              </li>
              <li className={styles.listElement}>Ожидайте решения о страховой выплате</li>
            </ul>
          </Typography>
        </AccordionDetails>
      </Accordion>
    </div>
  );
};
