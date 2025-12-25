import {
  Divider,
  FormControl,
  Grid,
  InputLabel,
  MenuItem,
  Select,
  SelectChangeEvent,
  Typography,
} from '@mui/material';
import { FC, useMemo, useState } from 'react';
import { useNavigate, useSearchParams } from 'react-router-dom';

import { routes } from 'app';
import { useAutoPolicies } from 'entities/auto/hooks/useAutoPolicies';
import AutoInsuranceItem from 'entities/auto/ui/AutoInsuranceItem';
import { Card, Loader } from 'shared/ui';
import { sortByDate } from 'shared/utils/date/sortByDate';
import { getDateFilterOptions, InsuranceDateFilter } from 'shared/utils/insuranceDate';
import { getStatusFilterOptions, InsuranceStatusFilter } from 'shared/utils/insuranceStatus';

const AutoList: FC = () => {
  const navigate = useNavigate();
  const [params] = useSearchParams();
  const { policies, isError, isLoading } = useAutoPolicies();

  const [statusFilter, setStatusFilter] = useState<InsuranceStatusFilter>(
    InsuranceStatusFilter.ALL
  );
  const [dateOrder, setDateOrder] = useState<InsuranceDateFilter>(InsuranceDateFilter.NEW);
  const onlyApproved: boolean = useMemo(() => !!params?.get('onlyApproved'), [params]);

  const filteredPolicies = useMemo(() => {
    let filtered = [...(policies || [])];

    if (statusFilter !== InsuranceStatusFilter.ALL) {
      filtered = filtered.filter((el) => el.insuranceStatus === statusFilter);
    }

    if (onlyApproved) {
      filtered = filtered.filter((el) => el.insuranceStatus === InsuranceStatusFilter.APPROVED);
    }

    filtered = filtered.sort((a, b) => sortByDate(a, b, dateOrder));

    return filtered;
  }, [policies, statusFilter, onlyApproved, dateOrder]);

  const handleStatusChange = (event: SelectChangeEvent<InsuranceStatusFilter>) => {
    setStatusFilter(event.target.value as InsuranceStatusFilter);
  };

  const handleDateChange = (event: SelectChangeEvent<InsuranceDateFilter>) => {
    setDateOrder(event.target.value as InsuranceDateFilter);
  };

  const handleCardClick = (id: string) => {
    navigate(`${routes.policies.auto}/${id}`);
  };

  if (isError) return <Typography color='error'>При получении данных возникла ошибка</Typography>;

  return (
    <>
      {isLoading && <Loader />}
      <Grid container gap={2} alignItems='center'>
        <FormControl sx={{ minWidth: 200 }}>
          <InputLabel>Статус</InputLabel>
          <Select value={statusFilter} onChange={handleStatusChange} label='Статус'>
            {getStatusFilterOptions().map(({ value, label }) => (
              <MenuItem key={value} value={value}>
                {label}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
        <FormControl sx={{ minWidth: 200 }}>
          <InputLabel>Дата создания</InputLabel>
          <Select value={dateOrder} onChange={handleDateChange} label='Дата создания'>
            {getDateFilterOptions().map(({ value, label }) => (
              <MenuItem key={value} value={value}>
                {label}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
      </Grid>
      <Divider sx={{ my: 3 }} />
      <Grid container flexWrap='wrap' gap={2} justifyContent='space-between' alignItems='center'>
        {filteredPolicies?.length ? (
          filteredPolicies.map((item) => (
            <Card key={item.autoInsuranceId} onClick={() => handleCardClick(item.autoInsuranceId)}>
              <AutoInsuranceItem insurance={item} />
            </Card>
          ))
        ) : (
          <Typography variant='h6' color='textSecondary'>
            Нет полисов для отображения.
          </Typography>
        )}
      </Grid>
    </>
  );
};

export default AutoList;
