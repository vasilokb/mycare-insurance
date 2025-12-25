import {
  Box,
  Button,
  Checkbox,
  FormControl,
  FormControlLabel,
  InputLabel,
  MenuItem,
  Select,
} from '@mui/material';
import AddIcon from '@mui/icons-material/Add';
import DeleteIcon from '@mui/icons-material/Delete';
import ClearAllIcon from '@mui/icons-material/ClearAll';
import { useNavigate } from 'react-router-dom';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { DateSortOrder, StatusFilter } from '../../types/TypesVacancy';
import { SearchInput } from '@packages/shared/src/components/SearchInput';
import {
  VACANCY_STATUS_OPTIONS,
  VACANCY_SORT_OPTIONS,
} from '@packages/shared/src/entities/info/const';

interface Props {
  onSearchChange: (term: string) => void;
  onSortDateChange: (order: DateSortOrder) => void;
  onStatusFilterChange: (status: StatusFilter) => void;
  onClearFilters: () => void;
  onToggleSelectionMode: () => void;
  onDeleteSelected: () => void;
  onSelectAll: (isSelected: boolean) => void;
  isSelectionMode: boolean;
  areAllVacanciesSelected: boolean;
  hasSelectedVacancies: boolean;
  currentSearchTerm: string;
  currentDateSortOrder: DateSortOrder;
  currentStatusFilter: StatusFilter;
  selectedVacancyIds: string[];
  searchErrorMessage: string;
}

export const VacanciesToolbar = ({
  onSearchChange,
  onSortDateChange,
  onStatusFilterChange,
  onClearFilters,
  onToggleSelectionMode,
  onDeleteSelected,
  onSelectAll,
  isSelectionMode,
  areAllVacanciesSelected,
  hasSelectedVacancies,
  currentSearchTerm,
  currentDateSortOrder,
  currentStatusFilter,
  searchErrorMessage,
  ...props
}: Props) => {
  const navigate = useNavigate();
  const toAddingVacancy = () => navigate(`${adminPanelRoutes.addingVacancy}`);

  return (
    <Box
      sx={{
        display: 'flex',
        flexDirection: 'column',
        gap: 4,
        p: 2,
        pb: 0,
        bgcolor: 'background.paper',
        borderRadius: 1,
        justifyContent: 'space-between',
      }}
    >
      <Box sx={{ display: 'flex', flexWrap: 'wrap', gap: 2, alignItems: 'center' }}>
        <Button
          onClick={toAddingVacancy}
          variant='contained'
          startIcon={<AddIcon />}
          sx={{ minWidth: 'fit-content' }}
        >
          Добавить вакансию
        </Button>
        <Button
          onClick={onToggleSelectionMode}
          variant='outlined'
          startIcon={<DeleteIcon />}
          color='error'
        >
          {isSelectionMode ? 'Отменить выбор' : 'Удалить'}
        </Button>
        {isSelectionMode && (
          <Button
            onClick={onDeleteSelected}
            variant='contained'
            color='error'
            disabled={!hasSelectedVacancies}
          >
            Удалить выбранные ({hasSelectedVacancies ? `${props.selectedVacancyIds.length}` : '0'})
          </Button>
        )}
        {isSelectionMode && (
          <FormControlLabel
            control={
              <Checkbox
                checked={areAllVacanciesSelected && hasSelectedVacancies}
                indeterminate={hasSelectedVacancies && !areAllVacanciesSelected}
                onChange={(e) => onSelectAll(e.target.checked)}
              />
            }
            label='Выбрать все'
          />
        )}
      </Box>

      <Box
        sx={{
          display: 'flex',
          flexWrap: 'wrap',
          alignItems: 'center',
          justifyContent: 'space-between',
        }}
      >
        <Button
          variant='outlined'
          startIcon={<ClearAllIcon />}
          color='secondary'
          onClick={onClearFilters}
        >
          Сбросить фильтры
        </Button>

        <SearchInput
          value={currentSearchTerm}
          onChange={onSearchChange}
          errorMessage={searchErrorMessage}
          label='Введите название вакансии'
        />

        <FormControl size='small' sx={{ minWidth: 150 }}>
          <InputLabel id='sort-date-label'>Сортировать по дате</InputLabel>
          <Select
            labelId='sort-date-label'
            id='sort-date-select'
            value={currentDateSortOrder}
            label='Сортировать по дате'
            onChange={(e) => onSortDateChange(e.target.value as DateSortOrder)}
          >
            {VACANCY_SORT_OPTIONS.map((option) => (
              <MenuItem key={option.value} value={option.value}>
                {option.label}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
        <FormControl size='small' sx={{ minWidth: 150 }}>
          <InputLabel id='status-select-label'>Статус</InputLabel>
          <Select
            labelId='status-select-label'
            id='status-select'
            value={currentStatusFilter}
            label='Статус'
            onChange={(e) => onStatusFilterChange(e.target.value as StatusFilter)}
          >
            <MenuItem value='ALL'>Все статусы</MenuItem>
            {VACANCY_STATUS_OPTIONS.map((option) => (
              <MenuItem key={option.value} value={option.value}>
                {option.label}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
      </Box>
    </Box>
  );
};
