import { StyledActionCard, StyledRowCard } from 'pages/News/styledComponents/StyledNewsCard';
import DeleteIcon from '@mui/icons-material/Delete';
import EditIcon from '@mui/icons-material/Edit';

export const ActionCard = ({ id, onDelete }: { id: string; onDelete: (id: string) => void }) => {
  return (
    <StyledRowCard>
      <div>Действия</div>
      <StyledActionCard>
        <DeleteIcon
          onClick={() => {
            onDelete(id);
          }}
        />
        <EditIcon />
      </StyledActionCard>
    </StyledRowCard>
  );
};
