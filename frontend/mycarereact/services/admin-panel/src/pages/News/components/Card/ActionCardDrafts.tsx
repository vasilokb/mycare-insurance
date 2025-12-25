import { StyledActionCard, StyledRowCard } from 'pages/News/styledComponents/StyledNewsCard';
import DeleteIcon from '@mui/icons-material/Delete';
import EditIcon from '@mui/icons-material/Edit';
import UploadFile from '@mui/icons-material/UploadFile';
import { useState } from 'react';
import { useNews } from 'shared/hooks/useNews';
import { INews } from '@packages/shared/src/entities/info';
import styles from './ActionCardDraft.module.scss';

interface Props {
  id: string;
  onDelete: (id: string) => void;
  onEdit: (item: INews) => void;
  item: INews;
}

export const ActionCardDrafts = ({ id, onDelete, onEdit, item }: Props) => {
  const { deleteNews, publishDraft } = useNews();
  const [error, setError] = useState<string | null>(null);

  const handleDelete = async () => {
    setError(null);
    try {
      await deleteNews(id);
      onDelete(id);
    } catch (error) {
      console.error('Ошибка при удалении черновика:', error);
      setError('Не удалось удалить черновик');
    }
  };

  const handlePublish = async () => {
    try {
      await publishDraft(id);
    } catch (error) {
      console.error('Ошибка при публикации черновика:', error);
      setError('Не удалось опубликовать черновик');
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
        <UploadFile onClick={handlePublish} />
        <EditIcon onClick={handleEdit} />
      </StyledActionCard>
      {error && <div className={styles.error}>{error}</div>}
    </StyledRowCard>
  );
};
