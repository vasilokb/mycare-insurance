// TODO - обернуть в useDebounce
import React, { useState, useEffect } from 'react';
import { TextField, InputAdornment, IconButton } from '@mui/material';
import SearchIcon from '@mui/icons-material/Search';
import ClearIcon from '@mui/icons-material/Clear';

interface Props {
  value: string;
  onChange: (searchValue: string) => void;
  errorMessage?: string;
  label?: string;
}

export const SearchInput = ({ value, onChange, errorMessage, label }: Props) => {
  const [inputValue, setInputValue] = useState(value);

  useEffect(() => {
    setInputValue(value);
  }, [value]);

  const handleInputChange = (event: React.ChangeEvent<HTMLInputElement>) => {
    const newValue = event.target.value;
    setInputValue(newValue);
    onChange(newValue);
  };

  const handleClearClick = () => {
    setInputValue('');
    onChange('');
  };

  return (
    <TextField
      variant='outlined'
      size='small'
      value={inputValue}
      onChange={handleInputChange}
      error={!!errorMessage}
      helperText={errorMessage || '\u00A0'}
      label={label}
      sx={{ width: 320, mt: '20px' }}
      InputProps={{
        startAdornment: (
          <InputAdornment position='start'>
            <SearchIcon />
          </InputAdornment>
        ),
        endAdornment: inputValue ? (
          <InputAdornment position='end'>
            <IconButton onClick={handleClearClick} edge='end' size='small'>
              <ClearIcon fontSize='small' />
            </IconButton>
          </InputAdornment>
        ) : null,
      }}
      FormHelperTextProps={{
        sx: {
          m: 0,
        },
      }}
    />
  );
};
