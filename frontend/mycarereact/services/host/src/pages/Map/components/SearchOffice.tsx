import { Box, FormControl, InputLabel, MenuItem, Select, SelectChangeEvent } from '@mui/material';
import { IOffice } from 'entities/info';
import { useState } from 'react';

interface IProps {
  handleOfficeClick: (office: { geo_lat: string; geo_lon: string }) => void;
  office: IOffice[];
}

export const SearchOffice = (props: IProps) => {
  const [selectedOffice, setSelectedOffice] = useState<string>('');

  const handleChange = (event: SelectChangeEvent<string>) => {
    const obj: IOffice | string = event.target.value;
    setSelectedOffice(obj);
    props.handleOfficeClick({
      geo_lat: obj.geo_lat,
      geo_lon: obj.geo_lon,
    });
  };
  return (
    <div>
      <Box sx={{ minWidth: 120, marginTop: '30px' }}>
        <FormControl sx={{ width: '40vw' }}>
          <InputLabel id='demo-simple-select-label'>Выберите офис</InputLabel>
          <Select
            labelId='demo-simple-select-label'
            id='demo-simple-select'
            value={selectedOffice}
            label='Выберите офис'
            onChange={handleChange}
          >
            {props.office.map((option) => (
              <MenuItem key={option.officeName} value={option}>
                {option.officeName}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
      </Box>
    </div>
  );
};
