import { Accordion, AccordionDetails, AccordionSummary, Box, Typography } from '@mui/material';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';
import styles from '../../../components/RiskTabs/TabElem.module.scss';

export const QuestionsConstructionsInstallationWorks = () => {
  return (
    <Box component="div" sx={{ mt: 7 }}>
      <Accordion sx={{ marginBottom: '20px', borderRadius: '10px' }}>
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls="panel1-content"
          id="panel1-header"
        >
          <Typography variant="body1" fontWeight="medium">
            Что влияет на стоимость полиса?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant="body1">
            Стоимость полиса зависит от местонахождения, площади, типа объекта страхования, а также
            выбранного типа риска страхования
          </Typography>
        </AccordionDetails>
      </Accordion>
      <Accordion
        sx={{
          marginBottom: '20px',
          borderRadius: '10px',
          '&:before': {
            display: 'none',
          },
        }}
      >
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls="panel2-content"
          id="panel2-header"
        >
          <Typography variant="body1" fontWeight="medium">
            Какие есть исключения из страхового покрытия?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant="body1" sx={{ fontWeight: 'medium', mb: 2 }}>
            Страхование строительно-монтажных работ не распространяется на
          </Typography>
          <Typography variant="body1" component="div">
            <ul className={styles.bulletList}>
              <li>
                Износ, коррозию, влияние других особых свойств или естественных качеств материалов,
                воздействие обычных для данной местности погодных условий и явлений.
              </li>
              <li>Исследовательские или экспериментальные работы</li>
              <li>Ошибки при проведении инженерных изысканий, проектировании.</li>
              <li>
                Случай заявления исков или требований о возмещении вреда, причиненного жизни и
                здоровью третьих лиц вследствие использования асбеста; появления грибка,
                использования любых токсичных материалов.
              </li>
            </ul>
          </Typography>
        </AccordionDetails>
      </Accordion>
      <Accordion
        sx={{
          borderRadius: '10px',
          '&:before': {
            display: 'none',
          },
        }}
      >
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls="panel3-content"
          id="panel3-header"
        >
          <Typography variant="body1" fontWeight="medium">
            Перечень необходимых документов при заключении договора страхования
            строительно-монтажных рисков?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant="body1" sx={{ mb: 2 }}>
            Перечень документов зависит от объекта строительства. Обязательными по любому объекту
            являются:
          </Typography>
          <ul className={styles.bulletList}>
            <li>Разрешение на строительство</li>
            <li>Копия договора подряда</li>
            <li>Сводный сметный расчет график строительства </li>
            <li>Стройгенплан</li>
          </ul>
        </AccordionDetails>
      </Accordion>
    </Box>
  );
};
