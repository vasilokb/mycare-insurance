import Box from '@mui/material/Box';
import { Button, Container, Typography, useMediaQuery, CardMedia } from '@mui/material';
import { useNavigate } from 'react-router-dom';
import { Swiper, SwiperSlide } from 'swiper/react';
import { Autoplay } from 'swiper/modules';
import { useNews } from 'entities/info';
import styles from './NewsMain.module.css';
import { useState } from 'react';

export const NewsMain: React.FC = () => {
  const navigate = useNavigate();
  const { news, isLoading, isError } = useNews();
  const [activeIndex, setActiveIndex] = useState(0);

  if (isLoading) return <div>Загрузка...</div>;
  if (isError) return <div>Ошибка загрузки данных</div>;

  const handleNewsClick = (newsId: string) => {
    navigate(`/news/${newsId}`);
  };

  return (
    <Box bgcolor='background.host_background' pt={5}>
      <Container>
        <Typography bgcolor='background.host_background' variant='h4_host'>
          Новости
        </Typography>

        <Box sx={{ display: 'flex', justifyContent: 'center', mt: 2, gap: '8px' }}>
          {news.map((_, index) => (
            <Box
              key={index}
              sx={{
                flexGrow: 1,
                height: '8px',
                borderRadius: '100px',
                background:
                  index === activeIndex ? `linear-gradient(90deg, #2E0A66, #A333B4)` : '#EDD6F0',
                margin: '32px auto 24px auto',
                transition: 'background-color 0.3s',
              }}
            />
          ))}
        </Box>

        <Box>
          <Swiper
            slidesPerView={1}
            spaceBetween={0}
            grabCursor
            speed={800}
            loop
            modules={[Autoplay]}
            onSlideChange={(swiper) => {
              const index = swiper.realIndex;
              setActiveIndex(index);
            }}
            className={styles.swiper}
          >
            {news.map((elem, i) => (
              <SwiperSlide key={elem.newsId}>
                <Box
                  className={styles.news_wrapper}
                  sx={{
                    padding: '24px 40px 74px 40px',
                  }}
                >
                  <Box
                    className={styles.image}
                    sx={{
                      width: '307px',
                      height: '254px',
                      overflow: 'hidden',
                    }}
                  >
                    <CardMedia
                      className={styles.image}
                      component='img'
                      image={typeof elem.file === 'string' ? elem.file : 'default-image-url.jpg'}
                      alt={elem.title}
                      sx={{
                        width: '307px',
                        height: '254px',
                        objectFit: 'contain',
                      }}
                    />
                  </Box>
                  <Box className={styles.text_wrapper}>
                    <Box>
                      <Typography component='h6' variant='h6_host' mb={2}>
                        {elem.title}
                      </Typography>
                      <Typography
                        sx={{
                          display: '-webkit-box',
                          WebkitBoxOrient: 'vertical',
                          overflow: 'hidden',
                          WebkitLineClamp: 2,
                        }}
                        component='h6'
                        mb={2}
                      >
                        {elem.text}
                      </Typography>
                    </Box>
                    <Button
                      variant='contained'
                      onClick={() => handleNewsClick(elem.newsId)}
                      sx={{
                        maxWidth: '180px',
                        width: '100%',
                      }}
                    >
                      Читать полностью
                    </Button>
                  </Box>
                </Box>
              </SwiperSlide>
            ))}
          </Swiper>
        </Box>
      </Container>
    </Box>
  );
};
