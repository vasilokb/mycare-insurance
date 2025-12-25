import Box from '@mui/material/Box';
import { Button, Typography, useMediaQuery } from '@mui/material';
import styles from './styles.module.scss';
import { register } from 'swiper/element/bundle';
import { sliderData } from './const';

register();

export const Slider = () => {
  const isTablet = useMediaQuery('(max-width:900px)');

  return (
    <div style={{ padding: '20px', paddingBottom: '50px' }}>
      <Box className={styles.sliderContainer}>
        <swiper-container
          class="mySwiper"
          slides-per-view={isTablet ? '1' : '3'}
          space-between={isTablet ? '0' : '-50px'}
          centeredSlides="true"
          grab-cursor="true"
          loop="true"
          navigation="true"
          speed="600"
          pagination="true"
          autoplay-delay="7000"
          autoplay-disable-on-interaction="false"
        >
          {sliderData.map((elem, i) => {
            return (
              <swiper-slide key={elem.containerTitle}>
                <Box component="div" bgcolor="halfVisiblePaper" className={styles.slideTextBlock}>
                  <p className={styles.slideTextTitle}>{elem.title}</p>
                  <Typography variant="body1" mb={4} component="p" className={styles.promoTitle}>
                    {elem.containerTitle}
                  </Typography>
                  <Button variant="contained">Подробнее</Button>
                </Box>
                <img className={styles.slideImage} src={elem.src} alt={`slide ${i} image`} />
              </swiper-slide>
            );
          })}
        </swiper-container>
      </Box>
    </div>
  );
};
