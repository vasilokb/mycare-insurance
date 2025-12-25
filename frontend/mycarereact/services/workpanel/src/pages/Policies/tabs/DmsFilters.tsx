import FilterAltOffIcon from '@mui/icons-material/FilterAltOff';
import SearchIcon from '@mui/icons-material/Search';
import CalendarMonthIcon from '@mui/icons-material/CalendarMonth';
import {
  Box,
  Button,
  FormControl,
  Grid,
  InputAdornment,
  MenuItem,
  Select,
  TextField,
} from '@mui/material';
import { Control, Controller } from 'react-hook-form';

import { FiltersForm } from './DmsList';

interface DmsFiltersProps {
  control: Control<FiltersForm>;
  dateInputType: 'text' | 'date';
  onDateTypeChange: (type: 'text' | 'date') => void;
  onReset: () => void;
}

export const DmsFilters = ({ control, dateInputType, onDateTypeChange, onReset }: DmsFiltersProps) => {
  return (
    <Grid container spacing={2} alignItems='center'>
      <Grid item xs={12} sm={3}>
        <Controller
          name='status'
          control={control}
          render={({ field }) => (
            <FormControl fullWidth size='small' sx={filterFieldSx}>
              <Select {...field} displayEmpty sx={filterSelectSx}>
                <MenuItem value='all'>Все</MenuItem>
                <MenuItem value='active'>Действует</MenuItem>
                <MenuItem value='suspended'>Приостановлен</MenuItem>
                <MenuItem value='expired'>Истек</MenuItem>
              </Select>
            </FormControl>
          )}
        />
      </Grid>
      <Grid item xs={12} sm={3}>
        <Controller
          name='date'
          control={control}
          render={({ field }) => (
            <TextField
              {...field}
              fullWidth
              size='small'
              placeholder='Срок действия'
              type={dateInputType}
              onFocus={() => onDateTypeChange('date')}
              onBlur={(e) => {
                if (!e.target.value) {
                  onDateTypeChange('text');
                }
                field.onBlur();
              }}
              InputProps={{
                startAdornment: (
                  <InputAdornment position='start'>
                    <CalendarMonthIcon fontSize='small' sx={{ color: '#9c8ad9' }} />
                  </InputAdornment>
                ),
              }}
              sx={filterTextFieldSx}
              InputLabelProps={{ shrink: false }}
            />
          )}
        />
      </Grid>
      <Grid item xs={12} sm={4}>
        <Controller
          name='search'
          control={control}
          render={({ field }) => (
            <TextField
              {...field}
              fullWidth
              size='small'
              placeholder='Номер полиса'
              InputProps={{
                startAdornment: (
                  <InputAdornment position='start'>
                    <SearchIcon fontSize='small' sx={{ color: '#9c8ad9' }} />
                  </InputAdornment>
                ),
              }}
              sx={filterTextFieldSx}
            />
          )}
        />
      </Grid>
      <Grid item xs={12} sm={2}>
        <Button
          variant='outlined'
          fullWidth
          startIcon={<FilterAltOffIcon sx={{ color: '#9c8ad9' }} />}
          sx={{
            height: 44,
            textTransform: 'none',
            borderColor: '#d6c7f7',
            color: '#7a3ec8',
            borderRadius: 2,
            '&:hover': { borderColor: '#b48bff', backgroundColor: 'rgba(122,62,200,0.06)' },
          }}
          onClick={onReset}
        >
          Сброс
        </Button>
      </Grid>
    </Grid>
  );
};

const filterFieldSx = {
  '& .MuiOutlinedInput-root': {
    borderRadius: 2,
    borderColor: '#d6c7f7',
    '& fieldset': { borderColor: '#d6c7f7' },
    '&:hover fieldset': { borderColor: '#b48bff' },
    '&.Mui-focused fieldset': { borderColor: '#7a3ec8' },
  },
  '& .MuiInputBase-input': { padding: '10px 12px' },
};

const filterSelectSx = {
  '& .MuiSelect-select': { display: 'flex', alignItems: 'center' },
};

const filterTextFieldSx = {
  '& .MuiOutlinedInput-root': {
    borderRadius: 2,
    '& fieldset': { borderColor: '#d6c7f7' },
    '&:hover fieldset': { borderColor: '#b48bff' },
    '&.Mui-focused fieldset': { borderColor: '#7a3ec8' },
  },
  '& .MuiInputBase-input': { padding: '10px 12px' },
};
