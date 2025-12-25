import { useState, useEffect } from 'react';
import { Sidebar } from 'pages/AdminPanel/components/Sidebar/Sidebar';
import { NewCard } from 'pages/News/components/NewCard';
import { getAllNews } from 'helpers/getAllNews';
import { StyledNewsContainer } from 'pages/News/styledComponents/StyledNewsContainer';
import { Typography } from '@mui/material';
import styles from '../AdminPanel/styles.module.css';

export const NewsPage: React.FC = () => {
  const [newsArray, setNews] = useState([]);

  useEffect(() => {
    getAllNews().then((data) => {
      setNews(data);
    });
  }, []);

  const onDelete = (id) => {
    setNews(newsArray.filter((el) => el.id !== id));
  };
  return (
    <div className={styles.container}>
      <Sidebar />
      <div className={styles.content}>
        <Typography variant="h3">Новости</Typography>
        <StyledNewsContainer>
          {newsArray.map((newElem) => (
            <NewCard key={newElem.id} newElem={newElem} onDelete={onDelete} />
          ))}
        </StyledNewsContainer>
      </div>
    </div>
  );
};
