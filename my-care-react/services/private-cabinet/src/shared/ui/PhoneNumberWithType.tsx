import { FC } from 'react';
import {
  ButtonBase,
  Container,
  FormControl,
  InputLabel,
  MenuItem,
  Select,
  TextField,
} from '@mui/material';
import { Control, Controller, UseFieldArrayRemove } from 'react-hook-form';
import ReactInputMask from 'react-input-mask';

import DeleteIcon from '@mui/icons-material/Delete';

import { TypePhone } from 'entities/user';

interface IProps {
  disabled?: boolean;
  handleDelete: UseFieldArrayRemove;
  index: number;
  control: Control;
}

const PhoneNumberWithType: FC<IProps> = ({ disabled, handleDelete, index, control }) => {
  return (
    <Container disableGutters sx={{ display: 'flex', justifyContent: 'space-between', mb: 1 }}>
      <FormControl variant="outlined" sx={{ width: 150, mr: 2 }} disabled={disabled}>
        <InputLabel id="phone-profile-label">Тип</InputLabel>
        <Controller
          render={({ field }) => (
            <Select
              label="Тип"
              value={field.value}
              onChange={field.onChange}
              onBlur={field.onBlur}
              disabled={field.disabled}
              inputRef={field?.ref}
              name={field.name}
            >
              {Object.entries(TypePhone).map(([key, value]) => (
                <MenuItem key={key} value={key}>
                  {value}
                </MenuItem>
              ))}
            </Select>
          )}
          name={`phones.${index}.type`}
          control={control}
        />
      </FormControl>
      <FormControl sx={{ flexGrow: 1 }} required>
        <Controller
          render={({ field, fieldState }) => (
            <ReactInputMask mask="+7(999)999-99-99" {...field} required disabled={disabled}>
              <TextField
                id="phone-profile-input"
                error={!!fieldState.error}
                required
                helperText={fieldState.error?.message}
                label="Телефон"
                variant="outlined"
              />
            </ReactInputMask>
          )}
          name={`phones.${index}.phone`}
          control={control}
        />
      </FormControl>
      <ButtonBase sx={{ ml: 2 }} onClick={() => handleDelete(index)} disabled={disabled}>
        <DeleteIcon />
      </ButtonBase>
    </Container>
  );
};

export default PhoneNumberWithType;
