import { useState } from 'react';
import { drafts } from '../MockNews';
import { BlockNew } from '../ui/BlockNew';
import { StyledNewsContainer } from '../styledComponents/StyledNewsContainer';
import { Button } from '@mui/material';
import { AddDrafts } from './Drafts/AddDrafts';

export const DraftsNews = () => {
  const [togle, setTogle] = useState(true);
  const [newsArray, setNews] = useState(drafts);

  const onDelete = (id: string) => {
    setNews(newsArray.filter((el) => el.news_id !== id));
  };
  return (
    <div>
      {togle ? (
        <>
          <Button
            variant="contained"
            onClick={() => {
              setTogle(false);
            }}
            sx={{ margin: '10px' }}
          >
            Добавить
          </Button>
          <StyledNewsContainer>
            <BlockNew data={newsArray} onDelete={onDelete} />
          </StyledNewsContainer>
        </>
      ) : (
        <AddDrafts setTogle={setTogle} />
      )}
    </div>
  );
};
