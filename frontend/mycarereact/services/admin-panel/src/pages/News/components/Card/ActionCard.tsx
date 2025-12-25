import { StyledActionCard, StyledRowCard } from 'pages/News/styledComponents/StyledNewsCard';
import DeleteIcon from '@mui/icons-material/Delete';
import EditIcon from '@mui/icons-material/Edit';
import { useNews } from 'shared/hooks/useNews';
import { INews } from '@packages/shared/src/entities/info';

interface Props {
  id: string;
  onDelete: (id: string) => void;
  onEdit: (item: INews) => void;
  item: INews;
}

export const ActionCard = ({ id, onDelete, onEdit, item }: Props) => {
  const { deleteNews } = useNews();

  const handleDelete = async () => {
    try {
      await deleteNews(id);
      onDelete(id);
    } catch (error) {
      console.error('Ошибка при удалении новости:', error);
    }
  };

  const handleEdit = () => {
    onEdit(item);
  };

  return (
    <StyledRowCard>
      <div>Действия</div>
      <StyledActionCard>
        <DeleteIcon onClick={handleDelete} />
        <EditIcon onClick={handleEdit} />
      </StyledActionCard>
    </StyledRowCard>
  );
};
