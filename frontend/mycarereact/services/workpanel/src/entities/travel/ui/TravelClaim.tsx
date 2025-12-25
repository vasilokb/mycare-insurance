import AirplanemodeActiveIcon from '@mui/icons-material/AirplanemodeActive';
import ErrorOutlineIcon from '@mui/icons-material/ErrorOutline';
import { Box, Button, Divider, Stack, Typography } from '@mui/material';
import { dateUtils } from '@packages/shared/src/utils/dateUtils';
import { FC, memo } from 'react';
import { InsuranceStatus } from 'shared/components';
import { LabelRow } from 'shared/components/LabelRow';
import { StringUtils } from 'shared/utils';
import { truncate } from 'shared/utils/truncateStr';
import { ITravelInsurance, travelProgramTypeMap } from '../types';

interface IProps {
  claim: ITravelInsurance;
}

interface LabelField {
  label: string;
  value: (data: ITravelInsurance) => string;
}

const TravelClaim: FC<IProps> = ({ claim }) => {
  const { aviationProgram, insuranceStatus } = claim;

  const labelFields: LabelField[] = [
    {
      label: 'Номер полиса:',
      value: (data: ITravelInsurance) => truncate(data.travelInsuranceId),
    },
    {
      label: 'Номер заявления:',
      value: (data: ITravelInsurance) => truncate(data.travelInsuranceId),
    },
    {
      label: 'Сумма выплаты:',
      value: (data: ITravelInsurance) => StringUtils.toRub(data.sumInsured),
    },
    {
      label: 'Тип программы:',
      value: (data: ITravelInsurance) =>
        data.travelProgram ? travelProgramTypeMap[data.travelProgram.travelProgramType] : '—',
    },
    {
      label: 'Дата подачи заявления:',
      value: (data: ITravelInsurance) =>
        dateUtils.parseDate(data.creationDate).toLocaleDateString('ru-RU'),
    },
  ];

  return (
    <>
      <Stack direction='row' spacing={1} justifyContent='center' alignItems='center'>
        <AirplanemodeActiveIcon color='secondary' />
        <Typography variant='h6'>{aviationProgram ? 'Авиация' : 'Путешествия'}</Typography>
      </Stack>
      <Divider sx={{ my: 2 }} />
      <Stack spacing={2}>
        {labelFields.map((field, index) => (
          <LabelRow key={index} label={field.label} value={field.value(claim)} truncate />
        ))}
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

export default memo(TravelClaim);
