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
import CheckIcon from '@mui/icons-material/Check';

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
  leftIcon?: React.ReactNode;
  selectSx?: any;
}

const ModernSelect: React.FC<ModernSelectProps> = ({
  label,
  value,
  onChange,
  options,
  placeholder = 'Выберите',
  inlineStyle,
  disabled = false,
  leftIcon,
  selectSx,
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
          '&&': {
            ...selectSx,
            backgroundColor: '#f3f3f5',
            fontFamily:
              'Montserrat, -apple-system, BlinkMacSystemFont, Segoe UI, system-ui, sans-serif',
            fontSize: '14px',
            '& .MuiOutlinedInput-notchedOutline': {
              borderColor: '#E9D5FF',
            },
            '&:hover .MuiOutlinedInput-notchedOutline': {
              borderColor: '#E9D5FF',
            },
            '&.Mui-focused .MuiOutlinedInput-notchedOutline': {
              borderColor: '#E9D5FF',
            },
            '& .MuiOutlinedInput-root': {
              minHeight: '44px !important',
              alignItems: 'center',
              backgroundColor: '#f3f3f5',
            },
            '& .MuiOutlinedInput-input': {
              padding: '7px 10.5px !important',
              boxSizing: 'border-box',
              lineHeight: '1.2',
            },
            '& .MuiSelect-select': {
              padding: '7px 10.5px !important',
              display: 'flex',
              alignItems: 'center',
              boxSizing: 'border-box',
            },
            '& .MuiSelect-icon': {
              top: '50% !important',
              transform: 'translateY(-50%) !important',
              color: '#6b7280',
            },
          },
        }}
        renderValue={(selected) => {
          const opt = options.find((o) => o.value === selected);
          return opt ? (
            <Box
              sx={{
                display: 'flex',
                alignItems: 'center',
                gap: '8px',
                pointerEvents: 'none',
              }}
            >
              {leftIcon && <Box sx={{ display: 'flex', alignItems: 'center' }}>{leftIcon}</Box>}
              {opt.icon && <Box sx={{ display: 'flex', alignItems: 'center' }}>{opt.icon}</Box>}
              <Typography
                sx={{
                  fontFamily:
                    'Montserrat, -apple-system, BlinkMacSystemFont, Segoe UI, system-ui, sans-serif',
                  fontSize: '14px',
                  lineHeight: '1.2',
                }}
              >
                {opt.label}
              </Typography>
            </Box>
          ) : (
            <Typography sx={{ color: '#6b7280' }}>{placeholder}</Typography>
          );
        }}
        MenuProps={{
          sx: {
            '&& .MuiPaper-root': {
              marginTop: '6px',
              borderRadius: 2,
              padding: 1,
              minWidth: 240,
              boxShadow: '0 10px 30px rgba(16,24,40,0.12)',
              backgroundColor: '#f3f3f5',
              border: '1px solid oklch(.902 .063 306.703)',
              fontFamily:
                'Montserrat, -apple-system, BlinkMacSystemFont, Segoe UI, system-ui, sans-serif',
              fontSize: '14px',
            },
            '& .MuiMenuItem-root': {
              borderRadius: 1,
              backgroundColor: '#f3f3f5',
              fontFamily:
                'Montserrat, -apple-system, BlinkMacSystemFont, Segoe UI, system-ui, sans-serif',
              fontSize: '14px',
              '&:hover': {
                backgroundColor: 'oklch(.902 .063 306.703 / 0.15)',
              },
              '&.Mui-selected': {
                backgroundColor: 'oklch(.902 .063 306.703 / 0.2)',
                '&:hover': {
                  backgroundColor: 'oklch(.902 .063 306.703 / 0.25)',
                },
              },
            },
          },
        }}
      >
        <Box sx={{ px: 1, py: 0.5 }}>
          <TextField
            value={filter}
            onChange={(e) => setFilter(e.target.value)}
            placeholder='Поиск'
            size='small'
            fullWidth
            InputProps={{
              startAdornment: (
                <InputAdornment position='start'>
                  <SearchIcon fontSize='small' />
                </InputAdornment>
              ),
              sx: {
                fontFamily:
                  'Montserrat, -apple-system, BlinkMacSystemFont, Segoe UI, system-ui, sans-serif',
                fontSize: '14px',
                '& .MuiOutlinedInput-root': {
                  backgroundColor: '#f3f3f5',
                },
                '& .MuiOutlinedInput-notchedOutline': {
                  borderColor: 'oklch(.902 .063 306.703)',
                },
              },
            }}
          />
        </Box>

        {filtered.length === 0 && (
          <MenuItem disabled>
            <Typography color='text.secondary'>Ничего не найдено</Typography>
          </MenuItem>
        )}

        {filtered.map((opt) => (
          <MenuItem
            key={opt.value}
            value={opt.value}
            sx={{
              py: 1,
              px: 1,
              display: 'flex',
              justifyContent: 'space-between',
              alignItems: 'center',
            }}
          >
            <Box display='flex' flexDirection='column' flexGrow={1}>
              <Box display='flex' alignItems='center' gap={1}>
                {opt.icon}
                <Typography
                  sx={{
                    fontFamily:
                      'Montserrat, -apple-system, BlinkMacSystemFont, Segoe UI, system-ui, sans-serif',
                    fontSize: '14px',
                  }}
                >
                  {opt.label}
                </Typography>
              </Box>
              {opt.subtitle && (
                <Typography variant='caption' color='text.secondary'>
                  {opt.subtitle}
                </Typography>
              )}
            </Box>
            {value === opt.value && (
              <CheckIcon sx={{ color: '#6b7280', marginLeft: 1 }} fontSize='small' />
            )}
          </MenuItem>
        ))}
      </Select>
    </FormControl>
  );
};

export default ModernSelect;
