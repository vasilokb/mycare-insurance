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
            Что влияет на стоимость полиса?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            На цену страховки влияет:
          </Typography>
          <ul className={styles.list}>
            <li className={styles.listElement}>возраст</li>
            <li className={styles.listElement}>регион обслуживания;</li>
            <li className={styles.listElement}>программа страхования</li>
          </ul>

          <Typography variant='body1' gutterBottom={true}>
            Заплатив несколько тысяч рублей за полис, вы сможете получить страховое покрытие на
            сумму в несколько миллионов рублей:
          </Typography>

          <ul className={styles.list}>
            <li className={styles.listElement}>
              амбулаторно-поликлинические услуги — 2 000 000 ₽;
            </li>
            <li className={styles.listElement}>
              экстренная и неотложная стационарная помощь — 3 000 000 ₽;
            </li>
            <li className={styles.listElement}>услуги стоматологии — 1 000 000 ₽</li>
          </ul>
          <Typography variant='body1' gutterBottom={true}>
            Цена полиса рассчитывается индивидуально после заполнения заявки.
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
            Как можно сэкономить на полисе ДМС?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            Вы можете компенсировать часть затрат на страховой полис при уплате налогов, ведь для
            ДМС предусмотрен частичный возврат НДФЛ. Право на налоговый вычет имеют физические лица
            и индивидуальные предприниматели с официальным доходом. Сумма возврата —13 % от
            стоимости полиса, но не более 15 600 рублей в год.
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
            В каких ситуациях мне поможет ДМС?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            В течение действия программы ДМС, вы можете поучить квалифицированную медицинскую помощь
            при травмах, заболеваниях, отравлениях или обострении хронического заболевания.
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
            Есть ли ограничения диагнозам, с которыми можно обращаться по полису?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            Не оплачиваются медицинские услуги, связанные с заболеваниями, состояниями и их
            осложнениями, указанными в полисе в разделе «Исключение». Образцы страховых документов
            представлены на сайте.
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
            В каких городах я могу пользоваться ДМС?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            Вы можете пользоваться ДМС только в том городе обслуживания, который вы выбрали при
            оформлении полиса. Например, если вы купили полис в Нижнем Новгороде, но приехали в
            Москву, то воспользоваться полисом в столице не получится.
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
            Когда начинает действовать период страхования по полису?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1' gutterBottom={true}>
            При оформлении полиса онлайн Клиент выбирает в разделе «условия страхования» дату начала
            действия полиса в предлагаемом календаре. При этом Клиент не может выбрать дату ранее,
            чем через 14 дней и позднее, чем через 30 дней от текущей даты.
          </Typography>
        </AccordionDetails>
      </Accordion>
    </div>
  );
};
