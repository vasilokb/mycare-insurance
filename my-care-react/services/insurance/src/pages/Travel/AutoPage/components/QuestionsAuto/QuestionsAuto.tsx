import { Accordion, AccordionDetails, AccordionSummary, Typography } from '@mui/material';
import styles from './Questions.module.scss';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';

export const QuestionsAuto = () => {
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
              Управление автомобилем в состоянии алкогольного, наркотического или токсикологического
              опьянения (любой степени)
            </li>
            <li className={styles.listElement}>Автовладелец является виновником ДТП</li>
            <li className={styles.listElement}>Автомобиль использовался для обучения вождению</li>
            <li className={styles.listElement}>
              Заводской брак или брак, допущенный во время восстановительного ремонта
            </li>
            <li className={styles.listElement}>
              Нарушение правил пожарной безопасности; пожар или взрыв при погрузке, выгрузке или
              перевозке горючих или взрывоопасных веществ и предметов, если застрахованный
              автомобиль не предназначен для таких целей
            </li>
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
            Как оформить полис на несколько стран?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant="body1" gutterBottom={true}>
            Просто выберите в момент оформления Green/Blue Card.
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
            Могу ли я оформить полис, находясь в поездке?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant="body1" gutterBottom={true}>
            Да. Но события, которые произошли до даты начала страхования, не будут считаться
            страховыми случаями.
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
            Чем отличается ОСАГО от КАСКО?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant="body1" gutterBottom={true} sx={{ mb: 2 }}>
            Каско является имущественным видом страхования, приобретая полис каско, вы обеспечиваете
            страховой защитой свой автомобиль. В рамках полиса ОСАГО страхуется ваша гражданская
            ответственность перед третьими лицами. Например: если вы стали виновником ДТП, страховая
            компания возместит ущерб жизни, здоровью или имуществу третьих лиц.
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
                Обеспечить безопасность на месте происшествия. Необходимо включить аварийную
                сигнализацию, установить знак аварийной остановки.
              </li>
              <li className={styles.listElement}>
                Связаться со своей страховой компанией и сообщить об аварии. Подробнее на сайте
              </li>
              <li className={styles.listElement}>
                Вызвать ДПС и скорую помощь, если нужно. Однако если авария произошла с участием
                только двух транспортных средств, у обоих участников ДТП есть действующие полисы
                ОСАГО, нет пострадавших и сумма ущерба очевидно не превышает 400 тыс. рублей, а
                страховщик каско готов урегулировать страховой случай без документов из ДПС, то
                можно самостоятельно оформить европротокол. Подробнее на сайте
              </li>
              <li className={styles.listElement}>
                Если у вас есть приложение вашей СК, то зафиксировать ДТП через него и сделать фото,
                а если нет — просто сделать фото. Подробнее на сайте
              </li>
              <li className={styles.listElement}>
                Предоставить страховой все необходимые документы, включая полученные от полиции.
                Подробнее на сайте
              </li>
            </ul>
          </Typography>
        </AccordionDetails>
      </Accordion>
    </div>
  );
};
