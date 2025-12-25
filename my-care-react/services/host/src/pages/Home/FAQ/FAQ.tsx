import React, { useState, useEffect } from 'react';
import { FAQItem } from 'pages/Home/FAQ/IFAQItems';
import { getFaq } from 'api/infoServiceApi';
import {
  Accordion,
  AccordionSummary,
  AccordionDetails,
  Typography,
  Container,
} from '@mui/material';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';
import style from './FAQ.module.scss';

interface FAQProps {
  typeFaqs: string[];
}

export const Faq: React.FC<FAQProps> = ({ typeFaqs }) => {
  const [expanded, setExpanded] = useState<string | false>(false);
  const [faqsState, setFaqs] = useState<FAQItem[]>([]);
  useEffect(() => {
    Promise.all(typeFaqs.map((type) => getFaq(type))).then((values) => {
      const allValuesArray: FAQItem[] = [];
      values.forEach((el) => {
        allValuesArray.push(...el);
      });
      setFaqs(allValuesArray);
    });
  }, [typeFaqs]);
  const handleChange =
    (panel: string) => (event: React.SyntheticEvent<Element, Event>, isExpanded: boolean) => {
      setExpanded(isExpanded ? panel : false);
    };
  return (
    <div style={{ padding: '40px' }}>
      <Container
        sx={{
          position: 'relative',
          padding: '20px',
          paddingTop: '60px',
          borderRadius: '20px',
          border: '2px solid white',
          borderColor: 'text.secondary',
          '& .MuiAccordion-root:before': { display: 'none' },
        }}
      >
        <Typography bgcolor="background.default" variant="h4" className={style.title}>
          Часто задаваемые вопросы
        </Typography>
        <div>
          {faqsState.map((faq, index) => (
            <Accordion
              key={index}
              expanded={expanded === `panel${index}`}
              onChange={handleChange(`panel${index}`)}
              sx={{ marginBottom: '20px', borderRadius: '10px' }}
            >
              <AccordionSummary expandIcon={<ExpandMoreIcon />}>
                <Typography variant="body1">{faq.question}</Typography>
              </AccordionSummary>
              <AccordionDetails>
                <Typography variant="body1">{faq.answer}</Typography>
              </AccordionDetails>
            </Accordion>
          ))}
        </div>
      </Container>
    </div>
  );
};
