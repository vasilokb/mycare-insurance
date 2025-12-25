import { List } from '@mui/material';
import { IVacancy } from '@packages/shared/src/entities/info';
import { VacancyItem } from '../VacancyItem/VacancyItem';

interface Props {
  displayedData: IVacancy[];
  isSelectionMode: boolean;
  selectedVacancyIds: string[];
  onVacancySelect: (id: string, isSelected: boolean) => void;
  onDeleteVacancy: (id: string) => void;
  refetchVacancies: () => void;
}

export const VacanciesList = ({
  displayedData,
  isSelectionMode,
  selectedVacancyIds,
  onVacancySelect,
  onDeleteVacancy,
  refetchVacancies,
}: Props) => {
  return (
    <List sx={{ width: '100%', bgcolor: 'background.paper' }}>
      {displayedData.map((vacancy) => (
        <VacancyItem
          key={vacancy.vacancyId}
          vacancy={vacancy}
          isSelectionMode={isSelectionMode}
          isSelected={selectedVacancyIds.includes(vacancy.vacancyId)}
          onSelect={onVacancySelect}
          onDelete={onDeleteVacancy}
          refetchVacancies={refetchVacancies}
        />
      ))}
    </List>
  );
};
