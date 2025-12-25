import Box from '@mui/material/Box';
import React, { useState, useRef } from 'react';
import { FormControl, OutlinedInput, InputAdornment, IconButton, Typography } from '@mui/material';
import SearchIcon from '@mui/icons-material/Search';
import CloseIcon from '@mui/icons-material/Close';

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
  const [message, setMessage] = useState<{ text: string; type: 'error' | 'success' | '' }>({
    text: '',
    type: '',
  });
  const [isFocused, setIsFocused] = useState(false);
  const inputRef = useRef<HTMLInputElement>(null);

  const handleInputChange = (event: React.ChangeEvent<HTMLInputElement>) => {
    const value = event.target.value;
    onChange(value);
    setShowSuggestions(true);

    if (value) {
      const validPattern = /^[a-zA-Zа-яА-Я\s'-]+$/;
      if (!validPattern.test(value)) {
        setMessage({ text: 'Допустимы только буквы, пробел, дефис и апостроф.', type: 'error' });
      } else {
        setMessage({ text: 'Введите имя, ИНН или название.', type: 'success' });
      }
    } else {
      setMessage({ text: 'Введите имя, ИНН или название.', type: 'success' });
    }
  };

  const handleClearClick = () => {
    onChange('');
    setShowSuggestions(false);
    setMessage({ text: 'Введите имя, ИНН или название.', type: 'success' });
  };

  const handleSuggestionClick = (suggestion: string) => {
    onChange(suggestion);
    setShowSuggestions(false);
    inputRef.current?.blur();
  };

  const handleFocus = () => {
    setIsFocused(true);
    if (inputValue) setShowSuggestions(true);
    else setMessage({ text: 'Введите имя, ИНН или название.', type: 'success' });
  };

  const handleBlur = () => {
    setTimeout(() => {
      setIsFocused(false);
      setShowSuggestions(false);
    }, 150);
  };

  const suggestions: ClientSuggestion[] = inputValue
    ? data.filter(
        (client) =>
          client.nameOfOrganization.toLowerCase().includes(inputValue.toLowerCase()) ||
          client.FioOfMember.toLowerCase().includes(inputValue.toLowerCase()) ||
          String(client.inn).includes(inputValue)
      )
    : [];

  return (
    <Box sx={{ position: 'relative', width: '400px' }}>
      <FormControl sx={{ width: '100%' }} variant='outlined'>
        <OutlinedInput
          value={inputValue}
          onChange={handleInputChange}
          placeholder='Введите наименование ЮЛ или ФИО представителя'
          inputRef={inputRef}
          sx={{
            fontSize: '1rem',
            fontWeight: '400',
            backgroundColor: '#f3f3f5',
            borderColor: 'oklch(.902 .063 306.703)',
            '& input::placeholder': {
              fontSize: '1rem',
              fontWeight: '400',
              color: '#606A7D',
            },
            '& .MuiInputBase-input': {
              padding: '3.5px 35px 3.5px 0',
            },
            '& .MuiOutlinedInput-notchedOutline': {
              borderColor: 'oklch(.902 .063 306.703)',
            },
          }}
          startAdornment={
            <InputAdornment position='start'>
              {inputValue ? (
                <IconButton onClick={handleClearClick} edge='start'>
                  <CloseIcon sx={{ fontSize: 14 }} />
                </IconButton>
              ) : (
                <SearchIcon color='disabled' sx={{ fontSize: 14 }} />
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
            color: message.type === 'error' ? '#F86847' : '#4CAF50',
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
            bgcolor: '#f3f3f5',
            boxShadow: 2,
            borderRadius: '0 0 12px 12px',
            zIndex: 10,
            maxHeight: 220,
            overflowY: 'auto',
            border: '1px solid oklch(.902 .063 306.703)',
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
                backgroundColor: '#f3f3f5',
                borderBottom: '1px solid oklch(.902 .063 306.703)',
                '&:hover': { backgroundColor: 'oklch(.902 .063 306.703 / 0.15)' },
                '&:last-child': { borderBottom: 'none' },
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
