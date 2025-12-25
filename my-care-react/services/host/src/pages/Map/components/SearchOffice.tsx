import { Box, FormControl, InputLabel, MenuItem, Select, SelectChangeEvent } from '@mui/material';
import { useState } from 'react';
import { IMapOffices } from '../types/MapTypes';
interface Props {
  handleOfficeClick: (office: { geo_lat: string; geo_lon: string }) => void;
  office: IMapOffices[];
}
export const SearchOffice = (props: Props) => {
  const [selectedOffice, setSelectedOffice] = useState<string>('');

  const handleChange = (event: SelectChangeEvent<string>) => {
    const obj: IMapOffices | string = event.target.value;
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
          <InputLabel id="demo-simple-select-label">Выберите офис</InputLabel>
          <Select
            labelId="demo-simple-select-label"
            id="demo-simple-select"
            value={selectedOffice}
            label="Выберите офис"
            onChange={handleChange}
          >
            {props.office.map((option) => (
              <MenuItem key={option.office_name} value={option}>
                {option.office_name}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
      </Box>
    </div>
  );
};
