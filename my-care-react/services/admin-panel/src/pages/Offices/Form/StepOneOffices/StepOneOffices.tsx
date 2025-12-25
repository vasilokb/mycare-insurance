import { Box, Button, Typography } from '@mui/material';
import { CityComponent } from 'pages/Offices/components/CityComponent';
import { useFormContext } from 'react-hook-form';

import { CommonTextField } from 'shared/ui/FormFields/FormFields';
interface Props {
  moveForward: () => void;
}
export const StepOneOffices = ({ moveForward }: Props) => {
  const { control } = useFormContext();

  return (
    <Box mt={5}>
      <Typography>Основная информация</Typography>
      <Box m={2}>
        <CityComponent name="city_id" control={control} />
      </Box>
      <Box m={2}>
        <CommonTextField name="officeName" control={control} rules={{ required: true }} />
      </Box>
      <Box m={2}>
        <CommonTextField name="phoneNumber" control={control} rules={{ required: true }} />
      </Box>
      <Box m={2}>
        <CommonTextField name="email" control={control} rules={{ required: true }} />
      </Box>
      <Box m={2}>
        <CommonTextField
          name="photoUrl"
          control={control}
          rules={{ required: false }}
          label="укажите ссылку на url с фото"
        />
      </Box>
      <Box m={3} textAlign="right">
        <Button
          type="button"
          variant="outlined"
          onClick={() => {
            moveForward();
          }}
        >
          Продолжить
        </Button>
      </Box>
    </Box>
  );
};
