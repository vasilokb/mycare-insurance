import React from 'react';
import { Box, Button, FormControlLabel, SelectChangeEvent, Stack } from '@mui/material';
import SearchInput from '../shared/components/SearchInput';
import ModernSelect from '../shared/ui/Select/ModernSelect';
import { ClientsFilterPanelProps } from '../shared/types/clients';
import DeleteOutlineIcon from '@mui/icons-material/DeleteOutline';
import HistoryOutlinedIcon from '@mui/icons-material/HistoryOutlined';
import ArrowDownwardIcon from '@mui/icons-material/ArrowDownward';
import ArrowUpwardIcon from '@mui/icons-material/ArrowUpward';
import { CustomCheckbox } from '../shared/ui/Checkbox/CustomCheckbox';

const STATUS_VALUE = [
  { value: 'Все', label: 'Все' },
  { value: 'Активный', label: 'Активный' },
  { value: 'Ожидает', label: 'Ожидает' },
  { value: 'Истек срок', label: 'Истек срок' },
  { value: 'На рассмотрении', label: 'На рассмотрении' },
  { value: 'Неактивный', label: 'Неактивный' },
  { value: 'Заблокирован', label: 'Заблокирован' },
  { value: 'Приостановлен', label: 'Приостановлен' },
];

const DATE_OF_REG_VALUE = [
  { value: 'Новые', label: 'Новые', icon: <ArrowUpwardIcon sx={{ fontSize: 14, mr: 1 }} /> },
  { value: 'Старые', label: 'Старые', icon: <ArrowDownwardIcon sx={{ fontSize: 14, mr: 1 }} /> },
];

const ClientsFilterPanel: React.FC<ClientsFilterPanelProps> = ({
  filters,
  onFiltersChange,
  selectedClients,
  filteredClients,
  onSelectAll,
  selectedClientsCount,
  onDeleteSelected,
}) => {
  const handleDateOfRegChange = (event: SelectChangeEvent<string> | string) => {
    const value = typeof event === 'string' ? event : String(event.target.value);
    onFiltersChange({ ...filters, dateOfReg: value as any });
  };

  const handleStatusChange = (event: SelectChangeEvent<string> | string) => {
    const value = typeof event === 'string' ? event : String(event.target.value);
    onFiltersChange({ ...filters, status: value as any });
  };

  const handleInputChange = (value: string) => {
    onFiltersChange({ ...filters, search: value });
  };

  return (
    <Box
      sx={{
        top: 0,
        background: 'rgba(255,255,255,0.9)',
        backdropFilter: 'blur(6px)',
        border: '1px solid #E5E7EB',
        borderRadius: '16px',
        boxShadow: '0 8px 24px rgba(16, 24, 40, 0.08)',
        mb: 3.5,
        p: '21px',
      }}
    >
      <Stack direction='row' justifyContent='space-between' alignItems='center' spacing={4}>
        <Box sx={{ position: 'relative', width: '400px' }}>
          <SearchInput
            inputValue={filters.search}
            onChange={handleInputChange}
            data={filteredClients}
            sx={{
              padding: '3.5px 35px',
              border: '1px solid #E9D5FF',
              borderRadius: 2,
              fontSize: 16,
              background: '#fff',
            }}
          />
        </Box>

        <Stack direction='row' spacing={4} alignItems='center'>
          <FormControlLabel
            control={
              <CustomCheckbox
                checked={
                  filteredClients.length > 0 &&
                  filteredClients.every((c) => selectedClients.includes(c.id.toString()))
                }
                onChange={(e) => onSelectAll(e.target.checked)}
              />
            }
            label='Выбрать все'
            sx={{
              '.MuiFormControlLabel-label': {
                fontSize: '12.25px',
                fontWeight: 500,
                color: '#606A7D',
                ml: '7px',
              },
            }}
          />

          <Stack direction='row' spacing={4} alignItems='center'>
            <ModernSelect
              value={filters.status}
              onChange={handleStatusChange}
              options={STATUS_VALUE}
              inlineStyle={{ minWidth: 150 }}
            />
            <ModernSelect
              value={filters.dateOfReg}
              onChange={handleDateOfRegChange}
              options={DATE_OF_REG_VALUE}
              inlineStyle={{ minWidth: 120 }}
            />
          </Stack>

          {selectedClientsCount > 0 && (
            <Stack direction='row' spacing={2} alignItems='center'>
              <Button
                variant='outlined'
                onClick={onDeleteSelected}
                sx={{
                  borderRadius: 2,
                  padding: '0 8.75px',
                  fontSize: 16,
                  fontWeight: 500,
                  borderColor: '#EF4444',
                  color: '#ffffff',
                  bgcolor: '#e5000b',
                  '&:hover': {
                    bgcolor: 'rgb(204,0,11)',
                  },
                }}
              >
                <DeleteOutlineIcon sx={{ mr: 1 }} /> Удалить ({selectedClientsCount})
              </Button>

              <Button
                variant='outlined'
                onClick={() => onFiltersChange({ search: '', dateOfReg: 'Новые', status: 'Все' })}
                sx={{
                  borderRadius: 2,
                  padding: '0 8.75px',
                  fontSize: 16,
                  fontWeight: 500,
                  borderColor: '#A259D9',
                  color: '#A259D9',
                  bgcolor: '#fff',
                  '&:hover': {
                    borderColor: '#7C3AED',
                    color: '#7C3AED',
                    bgcolor: '#F3F0FF',
                  },
                }}
              >
                <HistoryOutlinedIcon sx={{ mr: 1 }} /> Сброс
              </Button>
            </Stack>
          )}
        </Stack>
      </Stack>
    </Box>
  );
};

export default ClientsFilterPanel;
