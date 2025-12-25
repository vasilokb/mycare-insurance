import AirplanemodeActiveIcon from '@mui/icons-material/AirplanemodeActive';
import ErrorOutlineIcon from '@mui/icons-material/ErrorOutline';
import { Box, Button, Divider, Stack, Typography } from '@mui/material';
import { FC, memo } from 'react';
import { LabelRow } from 'shared/components/LabelRow';
import PoliciesStatus from 'shared/components/policiesStatus';
import { truncate } from 'shared/utils/truncateStr';
import { ITravelPolicy, travelProgramTypeMap } from '../../types';

interface IProps {
  policy: ITravelPolicy;
}

interface LabelField {
  label: string;
  value: (data: ITravelPolicy) => string;
}

const TravelPolicies: FC<IProps> = ({ policy }) => {
  const { paymentStatus } = policy;

  const labelFields: LabelField[] = [
    {
      label: 'Номер полиса:',
      value: (data: ITravelPolicy) => truncate(data.travelAgreementId),
    },
    {
      label: 'Номер договора:',
      value: (data: ITravelPolicy) => truncate(data.agreementNumber),
    },
    {
      label: 'Тип программы:',
      value: (data: ITravelPolicy) =>
        data.travelProgramType ? travelProgramTypeMap[data.travelProgramType] : '—',
    },
  ];

  return (
    <>
      <Stack direction='row' spacing={1} justifyContent='center' alignItems='center'>
        <AirplanemodeActiveIcon color='secondary' />
        <Typography variant='h6'>Путешествия</Typography>
      </Stack>
      <Divider sx={{ my: 2 }} />
      <Stack spacing={2}>
        {labelFields.map((field, index) => (
          <LabelRow key={index} label={field.label} value={field.value(policy)} truncate />
        ))}
      </Stack>
      <Box display='flex' justifyContent='space-between' alignItems='center' mt={3} mb={3}>
        <Typography fontWeight={300}>Статус:</Typography>
        <Typography textAlign='right'>
          <PoliciesStatus status={paymentStatus} />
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

export default memo(TravelPolicies);
