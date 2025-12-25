import { BrowserRouter } from 'react-router-dom';
import styles from './App.module.scss';
import { ModeProvider } from 'providers/ModeProvider';
import { MaterialProvider } from 'providers/MaterialProvider';
import { Box, Typography } from '@mui/material';
import Header from './Header';

const App = () => {
  return (
    <ModeProvider>
      <MaterialProvider>
        <div className={styles.layout}>
          <BrowserRouter>
            <Header />
            <Box bgcolor="background.default" className={styles.main}>
              <Typography color="text.secondary" variant="h4">
                Lorem ipsum, dolor sit amet consectetur adipisicing elit. Tenetur blanditiis ab
                excepturi tempora reprehenderit quia, explicabo incidunt ea provident. Vel, rem nisi
                nobis reiciendis, obcaecati enim facilis, explicabo quo est ad eaque inventore aut
                architecto harum laborum! Cum enim id maxime et laboriosam nihil mollitia ullam
                iusto quidem quas quae error ipsam iure alias ad ducimus excepturi voluptatem,
                assumenda, natus dolorem earum dolore esse. Qui, necessitatibus! Repellat enim
                similique perspiciatis commodi at provident deserunt dolorum blanditiis harum fugit
                libero incidunt nesciunt nisi rerum, nostrum illum vitae cupiditate voluptatibus.
                Ratione ex quasi corrupti harum eveniet inventore, atque recusandae ipsum eligendi
                vel! Lorem ipsum, dolor sit amet consectetur adipisicing elit. Tenetur blanditiis ab
                excepturi tempora reprehenderit quia, explicabo incidunt ea provident. Vel, rem nisi
                nobis reiciendis, obcaecati enim facilis, explicabo quo est ad eaque inventore aut
                architecto harum laborum! Cum enim id maxime et laboriosam nihil mollitia ullam
                iusto quidem quas quae error ipsam iure alias ad ducimus excepturi voluptatem,
                assumenda, natus dolorem earum dolore esse. Qui, necessitatibus! Repellat enim
                similique perspiciatis commodi at provident deserunt dolorum blanditiis harum fugit
                libero incidunt nesciunt nisi rerum, nostrum illum vitae cupiditate voluptatibus.
                Ratione ex quasi corrupti harum eveniet inventore, atque recusandae ipsum eligendi
                vel! Lorem ipsum, dolor sit amet consectetur adipisicing elit. Tenetur blanditiis ab
                excepturi tempora reprehenderit quia, explicabo incidunt ea provident. Vel, rem nisi
                nobis reiciendis, obcaecati enim facilis, explicabo quo est ad eaque inventore aut
                architecto harum laborum! Cum enim id maxime et laboriosam nihil mollitia ullam
                iusto quidem quas quae error ipsam iure alias ad ducimus excepturi voluptatem,
                assumenda, natus dolorem earum dolore esse. Qui, necessitatibus! Repellat enim
                similique perspiciatis commodi at provident deserunt dolorum blanditiis harum fugit
                libero incidunt nesciunt nisi rerum, nostrum illum vitae cupiditate voluptatibus.
                Ratione ex quasi corrupti harum eveniet inventore, atque recusandae ipsum eligendi
                vel!
              </Typography>
            </Box>
            <footer className={styles.footer}>footer</footer>
          </BrowserRouter>
        </div>
      </MaterialProvider>
    </ModeProvider>
  );
};

export default App;
