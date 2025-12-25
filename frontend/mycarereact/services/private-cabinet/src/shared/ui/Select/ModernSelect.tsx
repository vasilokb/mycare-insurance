import React, { useMemo, useState } from 'react';
import {
  Box,
  FormControl,
  InputLabel,
  Select,
  MenuItem,
  TextField,
  SelectChangeEvent,
  OutlinedInput,
  InputAdornment,
  Typography,
} from '@mui/material';
import SearchIcon from '@mui/icons-material/Search';
import ArrowDropDownIcon from '@mui/icons-material/ArrowDropDown';

export interface ModernOption {
  value: string;
  label: string;
  subtitle?: string;
  icon?: React.ReactNode;
}

export interface ModernSelectProps {
  label?: string;
  value: string;
  onChange: (value: string) => void;
  options: ModernOption[];
  placeholder?: string;
  inlineStyle?: React.CSSProperties;
  disabled?: boolean;
}

const ModernSelect: React.FC<ModernSelectProps> = ({
  label,
  value,
  onChange,
  options,
  placeholder = 'Выберите…',
  inlineStyle,
  disabled = false,
}) => {
  const [open, setOpen] = useState(false);
  const [filter, setFilter] = useState('');

  const filtered = useMemo(() => {
    const q = filter.trim().toLowerCase();
    if (!q) return options;
    return options.filter(
      (o) => o.label.toLowerCase().includes(q) || (o.subtitle || '').toLowerCase().includes(q)
    );
  }, [filter, options]);

  const handleChange = (e: SelectChangeEvent<string>) => {
    onChange(e.target.value as string);
  };

  return (
    <FormControl fullWidth style={inlineStyle} disabled={disabled}>
      {label && <InputLabel>{label}</InputLabel>}

      <Select
        style={inlineStyle}
        value={value}
        onChange={handleChange}
        displayEmpty
        open={open}
        onClose={() => setOpen(false)}
        onOpen={() => setOpen(true)}
        input={label ? <OutlinedInput label={label} /> : <OutlinedInput />}
        IconComponent={ArrowDropDownIcon}
        size='small'
        disabled={disabled}
        sx={{
          // force fixed height/padding with high specificity to override global styles
          '&&': {
            '& .MuiOutlinedInput-root': {
              minHeight: '44px !important',
              height: '44px !important',
              alignItems: 'center',
            },
            '& .MuiOutlinedInput-input': {
              padding: '10px 14px !important',
              height: '44px !important',
              boxSizing: 'border-box',
              lineHeight: '1.2',
            },
            '& .MuiSelect-select': {
              padding: '10px 14px !important',
              display: 'flex',
              alignItems: 'center',
              height: '44px !important',
              boxSizing: 'border-box',
            },
            '& .MuiSelect-icon': {
              top: '50% !important',
              transform: 'translateY(-50%) !important',
              color: '#6b7280',
            },
            '& .MuiFormControl-root': {
              height: '44px !important',
            },
          },
        }}
        renderValue={(selected) => {
          const opt = options.find((o) => o.value === selected);
          return opt ? (
            <Box display='flex' alignItems='center' gap={1}>
              {opt.icon}
              <Typography sx={{ fontFamily: 'Open Sans, sans-serif' }}>{opt.label}</Typography>
            </Box>
          ) : (
            <Typography sx={{ color: '#6b7280' }}>{placeholder}</Typography>
          );
        }}
        MenuProps={{
          sx: {
            '&& .MuiPaper-root': {
              borderRadius: 2,
              padding: 1,
              minWidth: 240,
              boxShadow: '0 10px 30px rgba(16,24,40,0.12)',
            },
          },
        }}
      >
        <Box sx={{ px: 1, py: 0.5 }}>
          <TextField
            value={filter}
            onChange={(e) => setFilter(e.target.value)}
            placeholder='Поиск…'
            size='small'
            fullWidth
            InputProps={{
              startAdornment: (
                <InputAdornment position='start'>
                  <SearchIcon fontSize='small' />
                </InputAdornment>
              ),
            }}
          />
        </Box>

        {filtered.length === 0 && (
          <MenuItem disabled>
            <Typography color='text.secondary'>Ничего не найдено</Typography>
          </MenuItem>
        )}

        {filtered.map((opt) => (
          <MenuItem key={opt.value} value={opt.value} sx={{ py: 1, px: 1 }}>
            <Box display='flex' flexDirection='column'>
              <Box display='flex' alignItems='center' gap={1}>
                {opt.icon}
                <Typography sx={{ fontFamily: 'Open Sans, sans-serif' }}>{opt.label}</Typography>
              </Box>
              {opt.subtitle && (
                <Typography variant='caption' color='text.secondary'>
                  {opt.subtitle}
                </Typography>
              )}
            </Box>
          </MenuItem>
        ))}
      </Select>
    </FormControl>
  );
};

export default ModernSelect;
