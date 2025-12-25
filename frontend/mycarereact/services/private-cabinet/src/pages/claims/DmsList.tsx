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

import { Card, Loader } from 'shared/ui';

import { routes } from 'app';
import { DmsInsuranceItem } from 'entities/dms';
import { useDmsPolicies } from 'entities/dms/hooks/useDmsPolicies';
import { sortByDate } from 'shared/utils/date/sortByDate';
import { getDateFilterOptions, InsuranceDateFilter } from 'shared/utils/insuranceDate';
import { getStatusFilterOptions, InsuranceStatusFilter } from 'shared/utils/insuranceStatus';

const DmsList: FC = () => {
  const navigate = useNavigate();
  const params = useSearchParams();
  const { policies, isError, isLoading } = useDmsPolicies();

  const [statusFilter, setStatusFilter] = useState<InsuranceStatusFilter>(
    InsuranceStatusFilter.ALL
  );
  const [dateOrder, setDateOrder] = useState<InsuranceDateFilter>(InsuranceDateFilter.NEW);
  const onlyApproved: boolean = useMemo(() => !!params?.[0]?.get('onlyApproved'), [params]);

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
    navigate(`${routes.claims.dms}/${id}`);
  };

  if (isError) return <Typography>При получении данных возникла ошибка</Typography>;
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
        {filteredPolicies?.map((item) => {
          return (
            <Card key={item.dmsInsuranceId} onClick={() => handleCardClick(item.dmsInsuranceId)}>
              <DmsInsuranceItem insurance={item} />
            </Card>
          );
        })}
      </Grid>
    </>
  );
};

export default DmsList;
