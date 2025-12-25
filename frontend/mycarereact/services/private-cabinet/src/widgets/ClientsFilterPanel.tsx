import React from 'react';
import {
  Box,
  Button,
  Checkbox,
  FormControl,
  FormControlLabel,
  FormGroup,
  SelectChangeEvent,
} from '@mui/material';
import FilterList from '@mui/icons-material/FilterList';
import CustomSelect from 'shared/ui/Select/CustomSelect';
import SearchInput from 'shared/components/SearchInput';
import { DATE_OF_REG_VALUE, STATUS_VALUE } from 'shared/utils/data/data';
import { ClientsFilterPanelProps } from 'shared/types';

const ClientsFilterPanel: React.FC<ClientsFilterPanelProps> = ({
  filters,
  onFiltersChange,
  selectedClients,
  filteredClients,
  onSelectAll,
}) => {
  const handleDateOfRegChange = (event: SelectChangeEvent<string>) => {
    onFiltersChange({ ...filters, dateOfReg: event.target.value });
  };

  const handleStatusChange = (event: SelectChangeEvent<string>) => {
    onFiltersChange({ ...filters, status: event.target.value });
  };

  const handleInputChange = (value: string) => {
    onFiltersChange({ ...filters, search: value });
  };

  return (
    <Box display='flex' gap={4} alignItems='center' justifyContent='space-between' mb={4}>
      <Box display='flex' gap={4} alignItems='center'>
        <CustomSelect
          label='Дата регистрации'
          value={filters.dateOfReg}
          onChange={handleDateOfRegChange}
          options={DATE_OF_REG_VALUE}
        />
        <CustomSelect
          label='Статус'
          value={filters.status}
          onChange={handleStatusChange}
          options={STATUS_VALUE}
        />
        <SearchInput
          inputValue={filters.search}
          onChange={handleInputChange}
          data={filteredClients}
        />
        <Button
          variant='outlined'
          onClick={() => onFiltersChange({ search: '', dateOfReg: 'Новые', status: 'Все' })}
          sx={{
            borderRadius: '8px',
            height: '60px',
            boxShadow: 'none',
            fontSize: '20px',
            fontWeight: 500,
            textTransform: 'none',
            px: 3,
            borderColor: '#A259D9',
            color: '#A259D9',
            '&:hover': {
              borderColor: '#7C3AED',
              color: '#7C3AED',
            },
          }}
        >
          <FilterList sx={{ mr: 1 }} />
          Сбросить
        </Button>
      </Box>
      <Box display='flex' gap={4} alignItems='center'>
        <FormControl>
          <FormGroup aria-label='position' row>
            <FormControlLabel
              value='end'
              control={
                <Checkbox
                  disableRipple
                  checked={
                    filteredClients.length > 0 &&
                    filteredClients.every((client) =>
                      selectedClients.includes(client.id.toString())
                    )
                  }
                  onChange={(e) => onSelectAll(e.target.checked)}
                  sx={{
                    color: '#DFE2EB',
                    '& .MuiSvgIcon-root': {
                      width: '40px',
                      height: '40px',
                    },
                  }}
                />
              }
              label='Выбрать все'
              labelPlacement='end'
              sx={{
                '.MuiFormControlLabel-label': {
                  fontSize: '20px',
                  fontWeight: 500,
                  color: '#606A7D',
                },
              }}
            />
          </FormGroup>
        </FormControl>
      </Box>
    </Box>
  );
};

export default ClientsFilterPanel;
