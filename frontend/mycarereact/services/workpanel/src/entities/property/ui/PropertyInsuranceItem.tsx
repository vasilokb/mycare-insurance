import ErrorOutlineIcon from '@mui/icons-material/ErrorOutline';
import MapsHomeWorkIcon from '@mui/icons-material/MapsHomeWork';
import { Box, Button, Divider, Stack, Typography } from '@mui/material';
import { dateUtils } from '@packages/shared/src/utils/dateUtils';
import { FC } from 'react';
import { InsuranceStatus } from 'shared/components';
import { LabelRow } from 'shared/components/LabelRow';
import { StringUtils } from 'shared/utils';
import { truncate } from 'shared/utils/truncateStr';
import { propertyType } from '../const';
import { IPropertyPolicy } from '../types';

interface IProps {
  insurance: IPropertyPolicy;
}

interface LabelField {
  label: string;
  value: (data: IPropertyPolicy) => string;
}

const PropertyInsuranceItem: FC<IProps> = ({ insurance }) => {
  const { insuranceStatus } = insurance;

  const labelFields: LabelField[] = [
    {
      label: 'Номер полиса:',
      value: (data: IPropertyPolicy) => truncate(data.propertyInsuranceId),
    },
    {
      label: 'Номер заявления:',
      value: (data: IPropertyPolicy) => truncate(data.propertyInsuranceId),
    },
    {
      label: 'Сумма выплаты:',
      value: (data: IPropertyPolicy) => StringUtils.toRub(data.cost),
    },
    {
      label: 'Тип недвижимости:',
      value: (data: IPropertyPolicy) => propertyType[data.propertyId.propertyType],
    },
    {
      label: 'Дата подачи заявления:',
      value: (data: IPropertyPolicy) =>
        dateUtils.parseDate(data.creationDate).toLocaleDateString('ru-RU'),
    },
  ];

  return (
    <>
      <Stack direction='row' spacing={1} justifyContent='center' alignItems='center'>
        <MapsHomeWorkIcon color='secondary' />
        <Typography variant='h6'>Недвижимость</Typography>
      </Stack>
      <Divider sx={{ my: 2 }} />
      <Stack spacing={2}>
        {labelFields.map((field, index) => (
          <LabelRow key={index} label={field.label} value={field.value(insurance)} truncate />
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

export default PropertyInsuranceItem;
