import { Accordion, AccordionDetails, AccordionSummary, Typography } from '@mui/material';
import styles from './Questions.module.scss';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';

export const QuestionsHouse = () => {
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
            Как определяется размер ущерба?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            Размер ущерба определяется в соответствии с условиями договора страхования (полиса) при
            этом стоимость работ и материалов рассчитывается исходя из среднерыночных цен на работы
            и материалы.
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
            Что такое страховая сумма? Разве полис не покроет всю стоимость ремонта?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            Выплаты по страховым случаям осуществляются в рамках страховой суммы, установленной в
            договоре. В зависимости от данного лимита считают все выплаты возмещения по страховым
            случаям. Сама сумма ограничивает максимально возможный размер компенсации.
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
            Что включают в себя восстановительные расходы?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            Восстановительные расходы включают в себя:
            <ul className={styles.list}>
              <li className={styles.listElement}>
                Расходы на материалы и запасные части для ремонта;
              </li>
              <li className={styles.listElement}>Расходы на оплату работ по ремонту;</li>
              <li className={styles.listElement}>
                Расходы по доставке имущества, материалов к месту ремонта.
              </li>
            </ul>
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
                При отсутствии угрозы для жизни и здоровья примите меры, чтобы предотвратить или
                уменьшить ущерб и спасти застрахованное имущество
              </li>
              <li className={styles.listElement}>
                Вызовите экстренные службы:
                <ul className={styles.list}>
                  <li className={styles.listElement}>при пожаре — сотрудников МЧС (телефон 112)</li>
                  <li className={styles.listElement}>
                    при противоправных действиях — сотрудников полиции (телефон 112)
                  </li>
                  <li className={styles.listElement}>
                    при повреждении водой — сотрудников управляющей компании, эксплуатирующей
                    организации, ДЭЗ, ТСЖ, специальных аварийных служб и т. п.
                  </li>
                </ul>
              </li>
              <li className={styles.listElement}>
                Сделайте фото и видео поврежденного имущества сразу после происшествия. Менять
                картину происшествия, например, передвигать вещи, можно, если это нужно для
                уменьшения ущерба.
              </li>
              <li className={styles.listElement}>
                В течение 5 календарных дней сообщите о случившемся в MyCare (Личный кабинет - Мои
                полисы - страховые полисы - заявление на выплату).
              </li>
            </ul>
          </Typography>
        </AccordionDetails>
      </Accordion>
    </div>
  );
};
