import { Autocomplete, TextField } from '@mui/material';
import styles from '../styles.module.css';
import type { OfficeData } from '../citiesData';
import type { SyntheticEvent } from 'react';

type Props = {
  offices: OfficeData[];
  value: string;
  onAutoComplete: (e: SyntheticEvent, newValue: string | null) => void;
};

export const Search = ({ offices, onAutoComplete, value }: Props) => {
  return (
    <Autocomplete
      sx={{ marginTop: '35px' }}
      filterOptions={(x) => x}
      value={value}
      disableListWrap={true}
      onChange={onAutoComplete}
      options={offices.map(
        (office) =>
          `${office.office_name} - ${office.city.name}, ${office.street} ${office.house_number}`
      )}
      renderInput={(params) => (
        <TextField
          {...params}
          label="Наши адреса"
          sx={{
            '& .MuiOutlinedInput-root': {
              '&.Mui-focused fieldset': {
                borderColor: '#7e57c2',
              },
            },
            '& .MuiInputLabel-outlined.Mui-focused': {
              color: '#7e57c2',
            },
            width: '500px',
          }}
          className={styles.customTextField}
        />
      )}
    />
  );
};
