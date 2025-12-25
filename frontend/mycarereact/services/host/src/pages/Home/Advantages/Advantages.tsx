import React from 'react';
import { Typography, Container, Box, Button } from '@mui/material';
import styles from './Advantages.module.scss';

export const Advantages: React.FC = () => {
  return (
    <Box className={styles.container} bgcolor='background.host_background'>
      <Container className={styles.container_wrap}>
        <Box className={styles.container} bgcolor='background.host_background'>
          <Box className={styles.wrapper} bgcolor='background.host_background'>
            <Box className={styles.card_mycare} bgcolor='background.host_background'>
              <Box className={styles.element_difference} bgcolor='background.host_background'>
                <Typography variant='h7_host' color='text.h5_color'>
                  НАШЕ ОТЛИЧИЕ
                </Typography>
              </Box>
              <div>
                <Typography variant='h3_host'>MY Care</Typography>
                <Typography variant='h5_host' component='h5' color='text.h5_color'>
                  Для тех,
                </Typography>
                <Typography variant='h5_host' component='h5' color='text.h5_color'>
                  кому важна надежность
                </Typography>
              </div>
              <Button variant='contained' className={styles.button_request}>
                Оставить заявку
              </Button>{' '}
              {/* TODO: узнать, что делает эта кнопка */}
            </Box>
            <div className={styles.treeItemsWrapper}>
              <div className={styles.twoItemsWrapper}>
                <Box className={styles.card} bgcolor='background.paper'>
                  <Typography component='h5' variant='h6_host' color='text.h5_color'>
                    Высокая надежность
                  </Typography>
                  <Typography component='h5' variant='h6_host' color='text.h5_color'>
                    рейтинг ruAAA
                  </Typography>
                  <Typography component='h5' variant='h6_host' color='text.h5_color'>
                    Эксперт РА
                  </Typography>
                  <Typography
                    variant='body1'
                    color='text.body1_color'
                    mt={1}
                    sx={{ letterSpacing: '1px' }}
                  >
                    Мы работаем с ведущими экспертами в области страхования.
                  </Typography>
                </Box>
                <Box className={styles.card} bgcolor='background.paper'>
                  <Typography component='h5' variant='h6_host' color='text.h5_color'>
                    16 000 000 клиентов
                  </Typography>
                  <Typography component='h5' variant='h6_host' color='text.h5_color'>
                    доверяют нам
                  </Typography>
                  <Typography color='text.body1_color' mt={1} sx={{ letterSpacing: '1px' }}>
                    Мы стремимся к высокому качеству обслуживания и индивидуальному подходу к
                    каждому клиенту.
                  </Typography>
                </Box>
              </div>
              <Box className={styles.card} bgcolor='background.paper'>
                <Typography component='h5' variant='h6_host' color='text.h5_color'>
                  120 млрд рублей страховых выплат за 2023 год
                </Typography>
                <Typography color='text.body1_color' mt={1} sx={{ letterSpacing: '1px' }}>
                  Мы стремимся обеспечить максимальную защиту и поддержку нашим клиентам в любых
                  ситуациях.
                </Typography>
              </Box>
            </div>
          </Box>
        </Box>
      </Container>
    </Box>
  );
};
