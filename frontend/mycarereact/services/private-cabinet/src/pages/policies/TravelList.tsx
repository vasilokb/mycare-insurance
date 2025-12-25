import { Divider, Grid, Typography } from '@mui/material';
import { routes } from 'app';
import { useTravelPolicies } from 'entities/travel';
import TravelPolicies from 'entities/travel/ui/policies/TravelPolicies';
import { FC } from 'react';
import { useNavigate, useSearchParams } from 'react-router-dom';
import { Card, Loader } from 'shared/ui';

const TravelList: FC = () => {
  const navigate = useNavigate();
  const params = useSearchParams();
  const { policies, isError, isLoading } = useTravelPolicies();

  // const [statusFilter, setStatusFilter] = useState<InsuranceStatusFilter>(
  //   InsuranceStatusFilter.ALL
  // );
  // const [dateOrder, setDateOrder] = useState<InsuranceDateFilter>(InsuranceDateFilter.NEW);
  // const onlyApproved: boolean = useMemo(() => !!params?.[0]?.get('onlyApproved'), [params]);

  // const filteredPolicies = useMemo(() => {
  //   let filtered = [...(claims || [])];

  //   if (statusFilter !== InsuranceStatusFilter.ALL) {
  //     filtered = filtered.filter((el) => el.insuranceStatus === statusFilter);
  //   }

  //   if (onlyApproved) {
  //     filtered = filtered.filter((el) => el.insuranceStatus === InsuranceStatusFilter.APPROVED);
  //   }

  //   filtered = filtered.sort((a, b) => sortByDate(a, b, dateOrder));

  //   return filtered;
  // }, [claims, statusFilter, onlyApproved, dateOrder]);

  // const handleStatusChange = (event: SelectChangeEvent<InsuranceStatusFilter>) => {
  //   setStatusFilter(event.target.value as InsuranceStatusFilter);
  // };

  // const handleDateChange = (event: SelectChangeEvent<InsuranceDateFilter>) => {
  //   setDateOrder(event.target.value as InsuranceDateFilter);
  // };

  const handleCardClick = (id: string) => {
    navigate(`${routes.policies.travel}/${id}`);
  };

  if (isError) return <Typography>При получении данных возникла ошибка</Typography>;
  return (
    <>
      {isLoading && <Loader />}
      <Grid container gap={2} alignItems='center'>
        {/* <FormControl sx={{ minWidth: 200 }}>
          <InputLabel>Статус</InputLabel>
          <Select value={statusFilter} onChange={handleStatusChange} label='Статус'>
            {getStatusFilterOptions().map(({ value, label }) => (
              <MenuItem key={value} value={value}>
                {label}
              </MenuItem>
            ))}
          </Select>
        </FormControl> */}
        {/* <FormControl sx={{ minWidth: 200 }}>
          <InputLabel>Дата создания</InputLabel>
          <Select value={dateOrder} onChange={handleDateChange} label='Дата создания'>
            {getDateFilterOptions().map(({ value, label }) => (
              <MenuItem key={value} value={value}>
                {label}
              </MenuItem>
            ))}
          </Select>
        </FormControl> */}
      </Grid>
      <Divider sx={{ my: 3 }} />
      <Grid container flexWrap='wrap' gap={2} justifyContent='space-between' alignItems='center'>
        {policies?.map((item) => {
          return (
            <Card
              key={item.travelInsuranceId}
              onClick={() => handleCardClick(item.travelInsuranceId)}
            >
              <TravelPolicies policy={item} />
            </Card>
          );
        })}
      </Grid>
    </>
  );
};

export default TravelList;
