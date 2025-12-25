import ErrorOutlineIcon from '@mui/icons-material/ErrorOutline';
import { Box, Button, Divider, Stack, Typography } from '@mui/material';
import { FC } from 'react';

import HealthAndSafetyIcon from '@mui/icons-material/HealthAndSafety';
import { InsuranceStatus } from 'shared/components';
import { LabelRow } from 'shared/components/LabelRow';
import { convertDate } from 'shared/utils/date/convertDate';
import { IDmsPolicy } from '../types';

interface IProps {
  insurance: IDmsPolicy;
}

const DmsInsuranceItem: FC<IProps> = ({ insurance }) => {
  const { dmsInsuranceId, insuranceStatus, startDate, endDate, dmsProgram } = insurance;

  return (
    <>
      <Stack direction='row' spacing={1} justifyContent='center' alignItems='center'>
        <HealthAndSafetyIcon color='secondary' />
        <Typography variant='h6'>Полис Здоровье</Typography>
      </Stack>
      <Divider sx={{ my: 2 }} />
      <Stack spacing={2}>
        <LabelRow label='Номер полиса:' value={dmsInsuranceId} truncate />
        <LabelRow label='Программа страхования:' value={dmsProgram.dmsType} />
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

export default DmsInsuranceItem;
