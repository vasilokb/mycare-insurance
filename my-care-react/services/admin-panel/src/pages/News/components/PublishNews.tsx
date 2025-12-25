import { news } from '../MockNews';
import { StyledNewsContainer } from '../styledComponents/StyledNewsContainer';
import { BlockNew } from '../ui/BlockNew';

export const PublishNews = () => {
  const onDelete = () => {
    // setNews(newsArray.filter((el) => el.id !== id));
  };
  return (
    <div>
      <StyledNewsContainer>
        <BlockNew data={news} onDelete={onDelete} />
      </StyledNewsContainer>
    </div>
  );
};
