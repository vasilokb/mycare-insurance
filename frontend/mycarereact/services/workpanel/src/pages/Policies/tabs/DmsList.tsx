import { Box, Grid } from '@mui/material';
import { FC, useMemo, useState } from 'react';
import { useForm } from 'react-hook-form';

import { DmsCard } from './DmsCard';
import { DmsFilters } from './DmsFilters';
import { mockDmsPolicies, DmsPolicy, DmsStatus } from 'shared/mocks/dmsPolicies';
import { parseDate } from './utils';

export interface FiltersForm {
  status: 'all' | DmsStatus;
  date: string;
  search: string;
}

const DmsList: FC = () => {
  const [dateInputType, setDateInputType] = useState<'text' | 'date'>('text');
  const { control, watch, reset } = useForm<FiltersForm>({
    defaultValues: { status: 'all', date: '', search: '' },
  });

  const statusFilter = watch('status');
  const policySearch = watch('search');
  const dateValue = watch('date');

  const filteredPolicies = useMemo(() => {
    let items: DmsPolicy[] = [...mockDmsPolicies];

    if (statusFilter !== 'all') {
      items = items.filter((item) => item.status === statusFilter);
    }

    if (policySearch.trim()) {
      const query = policySearch.trim().toLowerCase();
      items = items.filter((item) => item.policyNumber.toLowerCase().includes(query));
    }

    if (dateValue) {
      const target = new Date(dateValue);
      items = items.filter((item) => {
        const start = parseDate(item.validityStart);
        const end = parseDate(item.validityEnd);
        if (!start || !end) return false;
        return start <= target && target <= end;
      });
    }

    return items;
  }, [dateValue, policySearch, statusFilter]);

  const handleReset = () => {
    reset();
    setDateInputType('text');
  };

  return (
    <Box
      display='flex'
      flexDirection='column'
      gap={3}
      sx={{
        mt: 2,
        width: '100%',
        maxWidth: '100%',
        px: { xs: 1, md: 1.5 },
        mx: 0,
        overflowX: 'hidden',
        boxSizing: 'border-box',
      }}
    >
      <DmsFilters
        control={control}
        dateInputType={dateInputType}
        onDateTypeChange={setDateInputType}
        onReset={handleReset}
      />

      <Grid container spacing={2}>
        {filteredPolicies.map((policy) => (
          <Grid key={policy.id} item xs={12} md={6} lg={4}>
            <DmsCard policy={policy} />
          </Grid>
        ))}
      </Grid>
    </Box>
  );
};

export default DmsList;
