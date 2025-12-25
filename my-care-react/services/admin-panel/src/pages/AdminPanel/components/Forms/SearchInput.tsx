import React from 'react';
import { TextField, InputAdornment } from '@mui/material';
import SearchIcon from '@mui/icons-material/Search';

const SearchInput: React.FC = () => {
  return (
    <TextField
      variant="outlined"
      placeholder="Клиент..."
      InputProps={{
        endAdornment: (
          <InputAdornment position="end">
            <SearchIcon />
          </InputAdornment>
        ),
      }}
      sx={{ width: 250, mr: 5 }}
    />
  );
};

export default SearchInput;
