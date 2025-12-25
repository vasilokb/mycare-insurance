import React from 'react';
import { Autocomplete, TextField } from '@mui/material';
import { TCustomAutocompleteProps, TAutocompleteOption } from 'pages/Contracts/types/types';

const DropdownInput: React.FC<TCustomAutocompleteProps> = ({ options, label, onChange }) => {
  return (
    <Autocomplete
      options={options}
      getOptionLabel={(option: TAutocompleteOption) => option.title}
      onChange={(event, newValue) => {
        onChange(newValue);
      }}
      renderInput={(params) => <TextField {...params} label={label} variant='outlined' />}
      sx={{ width: 250, ml: 5 }}
    />
  );
};

export default DropdownInput;
