import { Box, CircularProgress, FormControl, InputLabel, MenuItem, Select } from '@mui/material';
import { useGetCitiesQuery } from '@packages/shared/src/entities/info';
import { FieldValues, useController, UseControllerProps } from 'react-hook-form';

export const CityComponent = (props: UseControllerProps<FieldValues, string>) => {
  const { data, isLoading, isError } = useGetCitiesQuery();
  const { field } = useController(props);

  if (isLoading) {
    <CircularProgress />;
  }

  if (isError)
    return (
      <Box sx={{ fontSize: '14px', textAlign: 'center', width: '600px', color: 'red' }}>
        Раздел с id городов временно недоступен
      </Box>
    );
  return (
    <div>
      <Box sx={{ minWidth: 120, marginTop: '30px' }}>
        <FormControl sx={{ width: '100%' }}>
          <InputLabel id='demo-simple-select-label'>Выберите офис</InputLabel>
          <Select
            labelId='demo-simple-select-label'
            id='demo-simple-select'
            value={field.value}
            label='Выберите офис'
            onChange={field.onChange}
            name={field.name}
          >
            {data?.map((option) => (
              <MenuItem key={option.name} value={option.name}>
                {option.name}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
      </Box>
    </div>
  );
};
