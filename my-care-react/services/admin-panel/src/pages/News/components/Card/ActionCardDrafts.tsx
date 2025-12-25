import { StyledActionCard, StyledRowCard } from 'pages/News/styledComponents/StyledNewsCard';
import DeleteIcon from '@mui/icons-material/Delete';
// import EditIcon from '@mui/icons-material/Edit';
import PublicIcon from '@mui/icons-material/Public';

export const ActionCardDrafts = ({
  id,
  onDelete,
}: {
  id: number;
  onDelete: (id: number) => void;
}) => {
  return (
    <StyledRowCard>
      <div>Действия</div>
      <StyledActionCard>
        <DeleteIcon
          onClick={() => {
            onDelete(id);
          }}
        />
        <PublicIcon />
      </StyledActionCard>
    </StyledRowCard>
  );
};
