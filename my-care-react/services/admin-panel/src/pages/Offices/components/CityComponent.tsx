import { Box, FormControl, InputLabel, MenuItem, Select } from '@mui/material';
import { useEffect, useState } from 'react';
import { FieldValues, useController, UseControllerProps } from 'react-hook-form';

export const CityComponent = (props: UseControllerProps<FieldValues, string>) => {
  const [cities, setCities] = useState([]);
  const [error, setError] = useState('');
  const { field } = useController(props);

  useEffect(() => {
    const getCitis = async () => {
      try {
        const response = await fetch('http://172.17.1.36:8000/api/v1/info-service/cities');
        if (!response.ok) {
          throw new Error('Network response was not ok ' + response.statusText);
        }
        const data = await response.json();
        setCities(data.results);
      } catch (error) {
        setError(error.message);
      }
    };
    getCitis();
  }, []);

  if (error)
    return (
      <Box sx={{ fontSize: '14px', textAlign: 'center', width: '600px', color: 'red' }}>
        Раздел с id городов временно недоступен : {error}
      </Box>
    );
  return (
    <div>
      <Box sx={{ minWidth: 120, marginTop: '30px' }}>
        <FormControl sx={{ width: '100%' }}>
          <InputLabel id="demo-simple-select-label">Выберите офис</InputLabel>
          <Select
            labelId="demo-simple-select-label"
            id="demo-simple-select"
            value={field.value}
            label="Выберите офис"
            onChange={field.onChange}
            name={field.name}
          >
            {cities.map((option) => (
              <MenuItem key={option.id} value={option.id}>
                {option.name}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
      </Box>
    </div>
  );
};
