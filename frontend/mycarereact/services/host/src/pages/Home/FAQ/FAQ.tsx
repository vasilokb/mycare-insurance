import React, { useState, FC } from 'react';
import {
  Accordion,
  AccordionSummary,
  AccordionDetails,
  Typography,
  Container,
  Box,
} from '@mui/material';
import { ExpandMoreIcon } from './assets/icons/ExpandMoreIcon';
import { ExpandLessIcon } from './assets/icons/ExpandLessIcon';

import { useFaq } from 'entities/info';

import style from './FAQ.module.scss';

export const Faq: FC = () => {
  const [expanded, setExpanded] = useState<string | false>(false);

  const { faqs } = useFaq();

  const handleChange =
    (panel: string) => (event: React.SyntheticEvent<Element, Event>, isExpanded: boolean) => {
      setExpanded(isExpanded ? panel : false);
    };
  return (
    <Box bgcolor='background.host_background' pt={5}>
      <Container className={style.container}>
        <Typography bgcolor='background.host_background' variant='h4_host' mb={3}>
          Часто задаваемые вопросы
        </Typography>
        <div>
          {faqs.map((faq, index) => (
            <Accordion
              key={faq?.faqNumber + '/' + faq?.tag}
              expanded={expanded === `panel${index}`}
              onChange={handleChange(`panel${index}`)}
            >
              <AccordionSummary
                expandIcon={expanded === `panel${index}` ? <ExpandLessIcon /> : <ExpandMoreIcon />}
              >
                <Typography variant='body1'>{faq.question}</Typography>
              </AccordionSummary>
              <AccordionDetails className={style.accordion_details}>
                <Typography variant='body1'>{faq.answer}</Typography>
              </AccordionDetails>
            </Accordion>
          ))}
        </div>
      </Container>
    </Box>
  );
};
