import { BrowserRouter } from 'react-router-dom';
import { Box, Typography } from '@mui/material';
import { Provider } from 'react-redux';
import { MaterialProvider, ModeProvider } from '@packages/shared/src/providers';
import Header from './Header';
import { store } from '@packages/shared/src/store';

import styles from './App.module.scss';

const App = () => {
  return (
    <Provider store={store}>
      <ModeProvider>
        <MaterialProvider>
          <div className={styles.layout}>
            <BrowserRouter>
              <Header />
              <Box bgcolor='background.default' className={styles.main}>
                <Typography color='text.secondary' variant='h4'>
                  Lorem ipsum, dolor sit amet consectetur adipisicing elit. Tenetur blanditiis ab
                  excepturi tempora reprehenderit quia, explicabo incidunt ea provident. Vel, rem
                  nisi nobis reiciendis, obcaecati enim facilis, explicabo quo est ad eaque
                  inventore aut architecto harum laborum! Cum enim id maxime et laboriosam nihil
                  mollitia ullam iusto quidem quas quae error ipsam iure alias ad ducimus excepturi
                  voluptatem, assumenda, similique perspiciatis commodi at provident deserunt
                  dolorum blanditiis harum fugit libero incidunt nesciunt nisi rerum, nostrum illum
                  vitae cupiditate voluptatibus. Ratione ex quasi corrupti harum eveniet inventore,
                  atque recusandae ipsum eligendi vel! Lorem ipsum, dolor sit amet consectetur
                  adipisicing elit. Tenetur blanditiis ab excepturi tempora reprehenderit quia,
                  explicabo incidunt ea provident. Vel, rem nisi nobis reiciendis, obcaecati enim
                  facilis, explicabo quo est ad eaque inventore aut architecto harum laborum! Cum
                  enim id maxime et laboriosam nihil mollitia ullam iusto quidem quas quae error
                  ipsam iure alias ad ducimus excepturi voluptatem, assumenda, natus dolorem earum
                  dolore esse. Qui, necessitatibus! Repellat enim similique perspiciatis commodi at
                  provident deserunt dolorum blanditiis harum fugit libero incidunt nesciunt nisi
                  rerum, nostrum illum vitae cupiditate voluptatibus. Ratione ex quasi corrupti
                  harum eveniet inventore, atque recusandae ipsum eligendi vel! Lorem ipsum, dolor
                  sit amet consectetur adipisicing elit. Tenetur blanditiis ab excepturi tempora
                  reprehenderit quia, explicabo incidunt ea provident. Vel, rem nisi nobis
                  reiciendis, obcaecati enim facilis, explicabo quo est ad eaque inventore aut
                  architecto harum laborum! Cum enim id maxime et laboriosam nihil mollitia ullam
                  iusto quidem quas quae error ipsam iure alias ad ducimus excepturi voluptatem,
                  assumenda, natus dolorem earum dolore esse. Qui, necessitatibus! Repellat enim
                  similique perspiciatis commodi at provident deserunt dolorum blanditiis harum
                  fugit libero incidunt nesciunt nisi rerum, nostrum illum vitae cupiditate
                  voluptatibus. Ratione ex quasi corrupti harum eveniet inventore, atque recusandae
                  ipsum eligendi vel!
                </Typography>
              </Box>
              <footer className={styles.footer}>footer</footer>
            </BrowserRouter>
          </div>
        </MaterialProvider>
      </ModeProvider>
    </Provider>
  );
};

export default App;
