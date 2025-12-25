import Box from '@mui/material/Box';
import React, { useState, useRef } from 'react';
import { FormControl, OutlinedInput, InputAdornment, IconButton, Typography } from '@mui/material';
import SearchIcon from '@mui/icons-material/Search';
import CancelIcon from '@mui/icons-material/Cancel';

type ClientSuggestion = {
  id: string | number;
  nameOfOrganization: string;
  FioOfMember: string;
  inn: number;
};

type SearchInputProps = {
  inputValue: string;
  onChange: (value: string) => void;
  data?: ClientSuggestion[];
};

const SearchInput: React.FC<SearchInputProps> = ({ inputValue, onChange, data = [] }) => {
  const [showSuggestions, setShowSuggestions] = useState(false);
  const [message, setMessage] = useState({ text: '', type: '' });
  const [isFocused, setIsFocused] = useState(false);
  const inputRef = useRef<HTMLInputElement>(null);

  const handleInputChange = (event: React.ChangeEvent<HTMLInputElement>) => {
    const value = event.target.value;
    onChange(value);
    setShowSuggestions(true);

    if (value) {
      const validPattern = /^[a-zA-Zа-яА-Я\s'-]+$/;
      if (!validPattern.test(value)) {
        setMessage({ 
          text: 'Допустимы символы: буквы, пробелы, тире (-), апостроф (’)', 
          type: 'error' 
        });
      } else {
        setMessage({ 
          text: 'Введите ФИО физ. лица.', 
          type: 'success' 
        });
      }
    } else {
      setMessage({ 
        text: 'Введите ФИО физ. лица.', 
        type: 'success' 
      });
    }
  };

  const handleClearClick = () => {
    onChange('');
    setShowSuggestions(false);
    setMessage({ text: 'Введите ФИО физ. лица.', type: 'success' });
  };

  const handleSuggestionClick = (suggestion: string) => {
    onChange(suggestion);
    setShowSuggestions(false);
    inputRef.current?.blur();
  };

  const handleFocus = () => {
    setIsFocused(true);
    if (inputValue) {
      setShowSuggestions(true);
    } else {
      setMessage({ text: 'Введите ФИО физ. лица.', type: 'success' });
    }
  };

  const handleBlur = () => {
    setTimeout(() => {
      setIsFocused(false);
      setShowSuggestions(false);
    }, 150);
  };

  const suggestions: ClientSuggestion[] =
    inputValue.length > 0
      ? data.filter(
          (client: ClientSuggestion) =>
            client.nameOfOrganization.toLowerCase().includes(inputValue.toLowerCase()) ||
            client.FioOfMember.toLowerCase().includes(inputValue.toLowerCase()) ||
            String(client.inn).includes(inputValue)
        )
      : [];

  return (
    <Box sx={{ position: 'relative', width: 366, height: '56px' }}>
      <FormControl sx={{ width: '100%' }} variant='outlined'>
        <OutlinedInput
          value={inputValue}
          onChange={handleInputChange}
          placeholder='Поиск по клиентам'
          inputRef={inputRef}
          sx={{
            fontSize: '20px',
            fontWeight: '400',
            '& input::placeholder': {
              fontSize: '20px',
              fontWeight: '400',
              color: '#606A7D',
            },
          }}
          endAdornment={
            <InputAdornment position='end'>
              {inputValue ? (
                <IconButton onClick={handleClearClick} edge='end'>
                  <CancelIcon />
                </IconButton>
              ) : (
                <SearchIcon color='disabled' />
              )}
            </InputAdornment>
          }
          onFocus={handleFocus}
          onBlur={handleBlur}
        />
      </FormControl>
      {isFocused && message.text && (
        <Typography
          sx={{
            position: 'absolute',
            bottom: '-28px',
            left: 0,
            fontSize: '12px',
            color: message.type === 'error' ? '#F86847' : message.type === 'success' ? '#4CAF50' : '#757575',
            pointerEvents: 'none',
          }}
        >
          {message.text}
        </Typography>
      )}
      {showSuggestions && suggestions.length > 0 && (
        <Box
          sx={{
            position: 'absolute',
            top: '100%',
            left: 0,
            width: '100%',
            bgcolor: '#fff',
            boxShadow: 2,
            borderRadius: '0 0 12px 12px',
            zIndex: 10,
            maxHeight: 220,
            overflowY: 'auto',
          }}
        >
          {suggestions.map((client) => (
            <Box
              key={client.id}
              sx={{
                px: 2,
                py: 1,
                cursor: 'pointer',
                fontSize: '18px',
                color: '#606A7D',
                '&:hover': { bgcolor: '#F3F4F6' },
              }}
              onMouseDown={() => handleSuggestionClick(client.nameOfOrganization)}
            >
              {client.nameOfOrganization} — {client.FioOfMember} — {client.inn}
            </Box>
          ))}
        </Box>
      )}
    </Box>
  );
};

export default SearchInput;