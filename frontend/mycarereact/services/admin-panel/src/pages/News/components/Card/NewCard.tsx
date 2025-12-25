import { StyledNewsCard, StyledRowCard } from 'pages/News/styledComponents/StyledNewsCard';
import { formatedDate } from 'helpers/formatedDate';
import { INews } from '@packages/shared/src/entities/info';
import { ActionCard } from './ActionCard';
import { ActionCardDrafts } from './ActionCardDrafts';

interface Props {
  newElem: INews;
  type: 'news' | 'draft';
  onDelete: (id: string) => void;
  onEdit: (item: INews) => void;
}

export const NewCard = ({ newElem, onDelete, onEdit, type }: Props) => {
  const formattedDate = formatedDate(newElem.publicationDatetime);
  return (
    <StyledNewsCard>
      <StyledRowCard>
        <div>Номер</div>
        <div>{newElem.newsId}</div>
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

      {type === 'news' ? (
        <ActionCard id={newElem.newsId} onDelete={onDelete} onEdit={onEdit} item={newElem} />
      ) : (
        <ActionCardDrafts id={newElem.newsId} onDelete={onDelete} onEdit={onEdit} item={newElem} />
      )}
    </StyledNewsCard>
  );
};
