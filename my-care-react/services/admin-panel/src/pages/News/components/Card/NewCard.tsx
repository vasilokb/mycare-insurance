import { ActionCard } from 'pages/News/components/Card/ActionCard';
import { StyledNewsCard, StyledRowCard } from 'pages/News/styledComponents/StyledNewsCard';
import { Draft, News } from '../../MockNews';
import { formatedDate } from 'helpers/formatedDate';

export const NewCard = ({
  newElem,
  onDelete,
}: {
  newElem: Draft | News;
  onDelete: (id: string) => void;
}) => {
  const formattedDate = formatedDate(newElem.publication_datetime);
  return (
    <StyledNewsCard>
      <StyledRowCard>
        <div>Номер</div>
        <div>{newElem.news_id}</div>
      </StyledRowCard>
      <StyledRowCard>
        <div>Дата публикации</div>
        <div>{formattedDate}</div>
      </StyledRowCard>
      <StyledRowCard>
        <div>Автор</div>
        {/* <div>{newElem?.user?.firstName || 'Нет автора'}</div> */}
      </StyledRowCard>
      <StyledRowCard>
        <div>Название новости</div>
        <div>{newElem.title}</div>
      </StyledRowCard>

      <ActionCard id={newElem.news_id} onDelete={onDelete} />
    </StyledNewsCard>
  );
};
