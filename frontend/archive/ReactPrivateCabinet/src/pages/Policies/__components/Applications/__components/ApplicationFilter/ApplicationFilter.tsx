import { FormControl, InputLabel, MenuItem, Select, type SelectChangeEvent } from '@mui/material';
import { useId } from 'react';

type Props = {
  productValue: string;
  statusValue: string;
  onChange: (e: SelectChangeEvent) => void;
};
export const ApplicationFilter = ({ productValue, statusValue, onChange }: Props) => {
  const labelId = useId();

  return (
    <section
      aria-label="Фильтры заявок на страхование"
      style={{ display: 'flex', gap: '10px', maxWidth: '400px' }}
    >
      <FormControl fullWidth={true}>
        <InputLabel id={labelId}>Продукт</InputLabel>
        <Select
          labelId={labelId}
          value={productValue}
          name="product"
          label="Продукты"
          onChange={onChange}
        >
          <MenuItem value="health">Здоровье</MenuItem>
          <MenuItem value="travel">Путешествия</MenuItem>
          <MenuItem value="property">Имущество</MenuItem>
          <MenuItem value="all">Все</MenuItem>
        </Select>
      </FormControl>
      <FormControl fullWidth={true}>
        <InputLabel id={labelId}>Статус заявки</InputLabel>
        <Select
          labelId={labelId}
          value={statusValue}
          name="status"
          label="Продукты"
          onChange={onChange}
        >
          <MenuItem value="accepted">Одобренные</MenuItem>
          <MenuItem value="pending">На рассмотрении</MenuItem>
          <MenuItem value="rejected">Отклоненные</MenuItem>
          <MenuItem value="all">Все</MenuItem>
        </Select>
      </FormControl>
    </section>
  );
};
