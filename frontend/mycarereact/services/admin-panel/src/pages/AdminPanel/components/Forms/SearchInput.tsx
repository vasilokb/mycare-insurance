import React from 'react';
import { TextField, InputAdornment } from '@mui/material';
import SearchIcon from '@mui/icons-material/Search';

type TSearchInputProps = {
  placeholder: string;
  position: 'start' | 'end';
  adornment: 'startAdornment' | 'endAdornment';
  height?: string;
  width?: string;
};

const SearchInput: React.FC<TSearchInputProps> = ({
  width,
  height,
  placeholder,
  position,
  adornment,
}) => {
  return (
    <TextField
      variant='outlined'
      placeholder={placeholder}
      InputProps={{
        [adornment]: (
          <InputAdornment position={position}>
            <SearchIcon />
          </InputAdornment>
        ),
      }}
      sx={{
        width: { width },
        mr: 5,
      }}
      inputProps={{ style: { height: height } }}
    />
  );
};

export default SearchInput;
