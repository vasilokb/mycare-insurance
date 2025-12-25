import DirectionsCarIcon from '@mui/icons-material/DirectionsCar';
import ErrorOutlineIcon from '@mui/icons-material/ErrorOutline';
import { Box, Button, Divider, Stack, Typography } from '@mui/material';
import { FC } from 'react';

import { InsuranceStatus } from 'shared/components';
import { LabelRow } from 'shared/components/LabelRow';
import { convertDate } from 'shared/utils/date/convertDate';
import { IAutoPolicy } from '../types';

interface IProps {
  insurance: IAutoPolicy;
}

const AutoInsuranceItem: FC<IProps> = ({ insurance }) => {
  const { autoInsuranceId, insuranceStatus, insuranceType, auto, startDate, endDate } = insurance;

  return (
    <>
      <Stack direction='row' spacing={1} justifyContent='center' alignItems='center'>
        <DirectionsCarIcon color='secondary' />
        <Typography variant='h6'>Полис Авто</Typography>
      </Stack>
      <Divider sx={{ my: 2 }} />
      <Stack spacing={2}>
        <LabelRow label='Номер заявки:' value={autoInsuranceId} truncate />
        <LabelRow label='Тип страхования:' value={insuranceType} />
        <LabelRow label='Гос. номер авто:' value={auto.autoRegNumber} />
        <LabelRow label='Марка/модель:' value={`${auto.brand} ${auto.model}`} />
        <LabelRow label='Владелец авто:' value='' />
        <LabelRow
          label='Срок действия:'
          value={`${convertDate(startDate)} - ${convertDate(endDate)}`}
        />
      </Stack>
      <Box display='flex' justifyContent='space-between' alignItems='center' mt={3} mb={3}>
        <Typography fontWeight={300}>Статус:</Typography>
        <Typography textAlign='right'>
          <InsuranceStatus status={insuranceStatus} />
        </Typography>
      </Box>
      <Stack spacing={2}>
        <Button
          sx={{ borderColor: 'gray', color: 'black' }}
          variant='outlined'
          startIcon={<ErrorOutlineIcon color='secondary' />}
        >
          Подробнее
        </Button>
      </Stack>
    </>
  );
};

export default AutoInsuranceItem;
