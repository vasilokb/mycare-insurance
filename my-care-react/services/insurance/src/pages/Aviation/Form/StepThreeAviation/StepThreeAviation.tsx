import { Box, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { CommonTextField, DatePickerFromCurrentDate } from 'shared/ui/FormFields/FormFields';
import { AviationNavigate } from '../AviationNavigate';

interface Props {
  moveBackward: () => void;
}

export const StepThreeAviation = ({ moveBackward }: Props) => {
  const { control, watch } = useFormContext();
  const defaultDate = watch('endDate');

  const handleBackward = () => {
    moveBackward();
  };

  return (
    <div className="step">
      <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
        Данные ВС
      </Typography>
      <Box mb={2} width="70%">
        <CommonTextField
          control={control}
          name="registrationNumber"
          label="Бортовой номер"
          rules={{ required: true }}
        />
      </Box>
      <Box mb={2} width="70%">
        <CommonTextField
          control={control}
          name="operatorName"
          label="ФИО эксплуатанта"
          rules={{ required: true }}
        />
      </Box>
      <Box mb={2} width="70%">
        <CommonTextField
          control={control}
          name="certificateNumber"
          label="Номер сертификата лётной годности"
          rules={{ required: true }}
        />
      </Box>
      <Box mb={2} width="70%">
        <DatePickerFromCurrentDate
          control={control}
          name="certificateValidity"
          rules={{ required: true }}
          minDate={new Date(defaultDate)}
          label="Дата окончания действия сертификата лётной годности"
        />
      </Box>
      <AviationNavigate handleBackward={handleBackward} />
    </div>
  );
};
