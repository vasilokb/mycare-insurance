import { ListItem, ListItemText, Typography, Box, Checkbox } from '@mui/material';
import { ActionMenu } from './ActionMenu';
import {
  useUpdateVacancyStatusMutation,
  IVacancy,
  VACANCY_STATUS_ENUM,
} from '@packages/shared/src/entities/info';
import { useNavigate } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { formatDateToBackend } from 'shared/utils/Date/formatDateToBack';
import { STATUS } from 'pages/Contracts/constants/const';
import { getStatusText } from 'helpers/getStatusText';

interface VacancyItemProps {
  vacancy: IVacancy;
  onActionSelected?: (vacancyId: string, actionName: string) => void;
  isSelectionMode: boolean;
  isSelected: boolean;
  onSelect: (id: string, isSelected: boolean) => void;
  onDelete: (id: string) => void;
  refetchVacancies: () => void;
}

export const VacancyItem = ({
  vacancy,
  onActionSelected,
  isSelectionMode,
  isSelected,
  onSelect,
  onDelete,
  refetchVacancies,
}: VacancyItemProps) => {
  const [updateVacancy] = useUpdateVacancyStatusMutation();
  const navigate = useNavigate();
  const vacancyStatusColor = STATUS[vacancy.status as keyof typeof STATUS];

  const formatDateTime = (isoString?: string) => {
    if (!isoString) return { date: '', time: '' };
    try {
      const date = new Date(isoString);
      const formattedDate = date.toLocaleDateString('ru-RU', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit',
      });
      const formattedTime = date.toLocaleTimeString('ru-RU', {
        hour: '2-digit',
        minute: '2-digit',
      });
      return { date: formattedDate, time: formattedTime };
    } catch (error) {
      console.error('Error parsing date:', isoString, error);
      return { date: isoString, time: '' };
    }
  };
  const { date: formattedDate, time: formattedTime } = formatDateTime(vacancy.createdAt);

  const handleMenuAction = async (actionName: string) => {
    try {
      const baseVacancyUpdateData = {
        ...vacancy,
        publicationDatetime: formatDateToBackend(Date()),
        updateVacancyToOfficeRequestDto: {
          officeName: vacancy.updateVacancyToOfficeRequestDto?.officeName || 'Office name',
        },
        updateVacancyToContactRequestDto: {
          lastName: vacancy.contact?.lastName || 'Cat',
        },
      };

      let updatePayload: IVacancy = { ...baseVacancyUpdateData };

      switch (actionName) {
        case 'Редактировать':
          navigate(`${adminPanelRoutes.editingVacancy}/${vacancy.vacancyId}`);
          onActionSelected?.(vacancy.vacancyId, actionName);
          break;
        case 'Опубликовать':
          updatePayload = {
            ...baseVacancyUpdateData,
            status: VACANCY_STATUS_ENUM.PUBLISHED,
            publicationDate: formatDateToBackend(Date()),
          };
          await updateVacancy({
            id: vacancy.vacancyId,
            data: updatePayload,
          }).unwrap();
          refetchVacancies();
          break;
        case 'Закрыть':
          updatePayload = {
            ...baseVacancyUpdateData,
            status: VACANCY_STATUS_ENUM.CLOSED,
          };
          await updateVacancy({
            id: vacancy.vacancyId,
            data: updatePayload,
          }).unwrap();
          refetchVacancies();
          break;
        case 'Удалить':
          onDelete(vacancy.vacancyId);
          refetchVacancies();
          break;
        default:
          break;
      }
    } catch (error) {
      console.error(
        `Failed to perform action "${actionName}" for vacancy ${vacancy.vacancyId}:`,
        error
      );
    }
  };

  return (
    <ListItem divider sx={{ ml: 0 }}>
      {isSelectionMode && (
        <Checkbox
          checked={isSelected}
          onChange={(e) => onSelect(vacancy.vacancyId, e.target.checked)}
          sx={{ mr: 1 }}
        />
      )}
      <ListItemText
        primary={
          <Typography variant='body1' sx={{ fontWeight: 'bold' }}>
            {vacancy.title}
          </Typography>
        }
        sx={{ flex: 3 }}
      />
      <Box sx={{ flex: '0 0 auto', ml: 2, position: 'relative' }}>
        {!isSelectionMode && (
          <ActionMenu
            actions={['Редактировать', 'Опубликовать', 'Закрыть', 'Удалить']}
            onActionClick={handleMenuAction}
          />
        )}
      </Box>
      <ListItemText
        primary={
          <Typography variant='body2' color='text.secondary'>
            {formattedDate}
          </Typography>
        }
        sx={{ flex: 1, textAlign: 'center' }}
      />
      <ListItemText
        primary={
          <Typography variant='body2' color='text.secondary'>
            {formattedTime}
          </Typography>
        }
        sx={{ flex: 1, textAlign: 'center' }}
      />
      <ListItemText
        primary={
          <Typography variant='body2' sx={{ color: vacancyStatusColor, fontWeight: 'bold' }}>
            {getStatusText(vacancy.status) || 'Статус не определен'}
          </Typography>
        }
        sx={{ flex: 1, textAlign: 'center' }}
      />
    </ListItem>
  );
};
