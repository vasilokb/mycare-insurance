import { Box, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { DatePickerFromCurrentDate } from 'shared/ui/FormFields/FormFields';
import { Input } from '@packages/shared/src/components';
import { AviationNavigate } from '../AviationNavigate';
import { getDayAfterDate } from 'pages/Aviation/utils/utilits';

interface Props {
  moveBackward: () => void;
}

export const StepThreeAviation = ({ moveBackward }: Props) => {
  const { control, getValues } = useFormContext();
  const value = getValues();
  const minDateCertificate = getDayAfterDate(value.policyDate.endDate);

  const handleBackward = () => {
    moveBackward();
  };

  return (
    <div className='step'>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Данные ВС
      </Typography>
      <Box mb={2} width='70%'>
        <Input control={control} name='registrationNumber' rules={{ required: true }} />
      </Box>
      <Box mb={2} width='70%'>
        <Input control={control} name='operatorName' rules={{ required: true }} />
      </Box>
      <Box mb={2} width='70%'>
        <Input control={control} name='certificateNumber' rules={{ required: true }} />
      </Box>
      <Box mb={2} width='70%'>
        <DatePickerFromCurrentDate
          control={control}
          name='policyDate.certificateValidity'
          rules={{ required: true }}
          minDate={minDateCertificate}
          label='Дата окончания действия сертификата лётной годности'
        />
      </Box>
      <AviationNavigate handleBackward={handleBackward} />
    </div>
  );
};
