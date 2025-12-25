import React from 'react';
import { FormControl, OutlinedInput, InputAdornment, IconButton } from '@mui/material';
import SearchIcon from '@mui/icons-material/Search';
import CancelIcon from '@mui/icons-material/Cancel';

interface SearchInputProps {
  inputValue: string;
  onChange: (value: string) => void; // Изменено: теперь принимает string
}

const SearchInput: React.FC<SearchInputProps> = ({ inputValue, onChange }) => {
  const handleInputChange = (event: React.ChangeEvent<HTMLInputElement>) => {
    onChange(event.target.value); // Передаем значение, а не событие
  };

  const handleClearClick = () => {
    onChange(''); // Передаем пустую строку при очистке
  };

  return (
    <FormControl sx={{ width: 366 }} variant='outlined'>
      <OutlinedInput
        value={inputValue}
        onChange={handleInputChange} // Используем обработчик
        placeholder='Поиск...'
        sx={{
          fontSize: '16px',
          fontWeight: '400',
          '& input::placeholder': {
            fontSize: '16px',
            fontWeight: '400',
            color: '#606A7D',
          },
        }}
        endAdornment={
          <InputAdornment position='end'>
            {inputValue ? (
              <IconButton
                onClick={handleClearClick} // Используем обработчик очистки
                edge='end'
              >
                <CancelIcon />
              </IconButton>
            ) : (
              <SearchIcon color='disabled' />
            )}
          </InputAdornment>
        }
      />
    </FormControl>
  );
};

export default SearchInput;
