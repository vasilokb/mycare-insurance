import Box from '@mui/material/Box';
import { Button, Container, Typography, useMediaQuery } from '@mui/material';
import styles from './styles.module.scss';
import { Swiper, SwiperSlide } from 'swiper/react';
import { Autoplay } from 'swiper/modules';
import { sliderData } from './const';
import 'swiper/css';

export const Slider = () => {
  const isTablet = useMediaQuery('(max-width:900px)');

  return (
    <Container>
      <Typography variant='h4_host' component='h2' color='text.primary' pt={6} pb={5}>
        Услуги
      </Typography>
      <Box className={styles.sliderContainer}>
        <Swiper
          className='mySwiper'
          slidesPerView={isTablet ? 1 : 1.4}
          spaceBetween={20}
          grabCursor
          speed={800}
          loop
          autoplay={{
            delay: 5000,
            disableOnInteraction: false,
            pauseOnMouseEnter: true,
          }}
          modules={[Autoplay]}
        >
          {sliderData.map((elem, i) => (
            <SwiperSlide key={i}>
              <Box className={styles.slideCard}>
                <img className={styles.slideImage} src={elem.src} alt={`slide ${i} image`} />
                <Box className={styles.gradientOverlay}>
                  <Typography
                    variant='h5_host'
                    component='h4'
                    fontWeight={600}
                    color='always_black'
                    mb={2}
                  >
                    {elem.title}
                  </Typography>
                  <Typography
                    className={styles.slideSubtitle}
                    fontFamily='Inter'
                    fontSize={14}
                    fontWeight={400}
                    component='h5'
                    mb={2}
                    color='#001A34'
                  >
                    {elem.containerTitle}
                  </Typography>
                  <Button variant='contained' className={styles.slideButton}>
                    Оформить
                  </Button>
                </Box>
              </Box>
            </SwiperSlide>
          ))}
        </Swiper>
      </Box>
    </Container>
  );
};
