import DirectionsCarIcon from '@mui/icons-material/DirectionsCar';
import ErrorOutlineIcon from '@mui/icons-material/ErrorOutline';
import { Box, Button, Divider, Stack, Typography } from '@mui/material';
import { FC, memo } from 'react';
import { LabelRow } from 'shared/components/LabelRow';
import PoliciesStatus from 'shared/components/policiesStatus';
import { convertDate } from 'shared/utils/date/convertDate';
import { truncate } from 'shared/utils/truncateStr';
import { IAutoPolicies } from '../../types';

interface IProps {
  policy: IAutoPolicies;
}

interface LabelField {
  label: string;
  value: (data: IAutoPolicies) => string | number;
}

const AutoPolicies: FC<IProps> = ({ policy }) => {
  const { paymentStatus } = policy;

  const labelFields: LabelField[] = [
    {
      label: 'Номер полиса:',
      value: (data: IAutoPolicies) => truncate(data.agreementNumber),
    },
    {
      label: 'Номер договора:',
      value: (data: IAutoPolicies) => truncate(data.autoInsuranceDto.autoInsuranceId),
    },
    {
      label: 'Дата создания договора:',
      value: (data: IAutoPolicies) => truncate(convertDate(data.date)),
    },
    // {
    //   label: 'Тип программы:',
    //   value: (data: IAutoPolicies) =>
    //     data. ? travelProgramTypeMap[data.travelProgramType] : '—',
    // },
  ];

  return (
    <>
      <Stack direction='row' spacing={1} justifyContent='center' alignItems='center'>
        <DirectionsCarIcon color='secondary' />
        <Typography variant='h6'>Авто</Typography>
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

export default memo(AutoPolicies);
