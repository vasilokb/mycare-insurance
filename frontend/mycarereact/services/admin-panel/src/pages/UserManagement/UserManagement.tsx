import styles from '../AdminPanel/styles.module.css';
import { AdminPanel } from 'pages/AdminPanel/AdminPanel';
import { Button, Checkbox, FormControlLabel, FormGroup, Typography, Box } from '@mui/material';
import { DatePicker, LocalizationProvider } from '@mui/x-date-pickers';
import { ru as ruLocale } from 'date-fns/locale/ru';
import { AdapterDateFns } from '@mui/x-date-pickers/AdapterDateFnsV3';
import { useState } from 'react';
import SearchInput from 'pages/AdminPanel/components/Forms/SearchInput';
import TableComponent from 'pages/AdminPanel/components/Table/TableComponent';
import { columns, tableData } from 'pages/AdminPanel/components/MockData/mockUserManagement';
import { COLUMN_NAMES } from 'pages/Contracts/constants/const';
import { dateUtils } from '@packages/shared/src/utils';

export const UserManagement: React.FC = () => {
  const [startDate, setStartDate] = useState<Date | null>(new Date());
  const [endDate, setEndDate] = useState<Date | null>(dateUtils.getAdjustedDate(1, 'day'));

  const handleStartDateChange = (newStartDate: Date) => {
    setStartDate(newStartDate);
    setEndDate(dateUtils.getAdjustedDate(1, 'day', newStartDate));
  };

  const handleEndDateChange = (newEndDate: Date) => {
    setEndDate(newEndDate);
  };

  const handleFormReset = () => {
    setStartDate(null);
    setEndDate(null);
  };

  return (
    <AdminPanel>
      <Box
        sx={{
          bgcolor: 'background.paper',
          width: '100%',
          position: 'relative',
          minHeight: '1000px',
        }}
      >
        <div className={styles.content}>
          <Typography variant='h4'>Управление пользователями</Typography>
          <br />
          <LocalizationProvider dateAdapter={AdapterDateFns} adapterLocale={ruLocale}>
            <div className={styles.filtersDate}>
              <Typography>Дата операции:</Typography>
              <Typography>с</Typography>
              <DatePicker
                label='Начальная дата'
                value={startDate}
                onChange={handleStartDateChange}
                maxDate={dateUtils.getAdjustedDate(-1, 'day', endDate)}
              />
              <Typography>по</Typography>
              <DatePicker
                label='Конечная дата'
                value={endDate}
                onChange={handleEndDateChange}
                minDate={dateUtils.getAdjustedDate(1, 'day', startDate)}
              />
            </div>
            <div className={styles.filtersType}>
              <Typography>Тип операции:</Typography>
              <FormGroup row>
                <FormControlLabel control={<Checkbox color='primary' />} label='Block' />
                <FormControlLabel control={<Checkbox color='primary' />} label='Unblock' />
                <FormControlLabel control={<Checkbox color='primary' />} label='AutoUnblock' />
              </FormGroup>
              <SearchInput
                height='10px'
                width='300px'
                placeholder='Пользователь...'
                position='start'
                adornment='startAdornment'
              />
              <Button
                sx={{ width: '20px' }}
                variant='outlined'
                size='large'
                onClick={handleFormReset}
              >
                Сброс
              </Button>
            </div>
            <TableComponent columns={columns} data={tableData} columnNames={COLUMN_NAMES} />
          </LocalizationProvider>
        </div>
      </Box>
    </AdminPanel>
  );
};
