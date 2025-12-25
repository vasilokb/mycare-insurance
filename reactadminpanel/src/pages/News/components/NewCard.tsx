import { ActionCard } from 'pages/News/components/ActionCard';
import { StyledNewsCard, StyledRowCard } from 'pages/News/styledComponents/StyledNewsCard';
import { News } from '../MockNews';
import { formatedDate } from 'helpers/formatedDate';

export const NewCard = ({ newElem, onDelete }: { newElem: News; onDelete: (id) => void }) => {
  const formattedDate = formatedDate(newElem.publication_datetime);
  return (
    <StyledNewsCard>
      <StyledRowCard>
        <div>Номер</div>
        <div>{newElem.id}</div>
      </StyledRowCard>
      <StyledRowCard>
        <div>Дата публикации</div>
        <div>{formattedDate}</div>
      </StyledRowCard>
      <StyledRowCard>
        <div>Автор</div>
        <div>{newElem?.user?.firstName || 'Нет автора'}</div>
      </StyledRowCard>
      <StyledRowCard>
        <div>Название новости</div>
        <div>{newElem.title}</div>
      </StyledRowCard>
      <ActionCard id={newElem.id} onDelete={onDelete} />
    </StyledNewsCard>
  );
};
