import { FC, memo } from 'react';
import { Accordion, AccordionDetails, AccordionSummary, Box, Typography } from '@mui/material';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';

const QuestionsCargo: FC = () => {
  return (
    <Box sx={{ mt: 7 }}>
      <Accordion sx={{ marginBottom: '20px', borderRadius: '10px' }}>
        <AccordionSummary
          expandIcon={<ExpandMoreIcon />}
          aria-controls='panel1-content'
          id='panel1-header'
        >
          <Typography variant='body1' fontWeight='medium'>
            Квартира используется, как офис и сдается в аренду. Можно ее застраховать?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1'>
            Помещения, используемые в коммерческих целях, не подлежат страхованию по программе
            защиты жилья. Предлагаем рассмотреть другие продукты «MyCare», разработанные для такой
            недвижимости.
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
          aria-controls='panel2-content'
          id='panel2-header'
        >
          <Typography variant='body1' fontWeight='medium'>
            Что такое страховая сумма? Разве полис не покроет всю стоимость ремонта?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1'>
            Выплаты по страховым случаям осуществляются в рамках страховой суммы, установленной в
            договоре. В зависимости от данного лимита считают все выплаты возмещения по страховым
            случаям. Сама сумма ограничивает максимально возможный размер компенсации.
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
          aria-controls='panel4-content'
          id='panel4-header'
        >
          <Typography variant='body1' fontWeight='medium'>
            Что делать при наступлении страхового случая?
          </Typography>
        </AccordionSummary>
        <AccordionDetails>
          <Typography variant='body1'>
            Помещения, используемые в коммерческих целях, не подлежат страхованию по программе
            защиты жилья. Предлагаем рассмотреть другие продукты «MyCare», разработанные для такой
            недвижимости.
          </Typography>
        </AccordionDetails>
      </Accordion>
    </Box>
  );
};

export default memo(QuestionsCargo);
