import { Checkbox, FormControlLabel, Typography } from '@mui/material';
import {
  CommonTextField,
  CommonSelectField,
  CommonDatePicker,
} from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS, GENDER_OPTIONS } from 'shared/ui/FormFields/const';
import { useFormContext } from 'react-hook-form';
import { useState } from 'react';
import { AnimatePresence, motion } from 'framer-motion';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';

export const PolicyholderBlock = () => {
  const { control } = useFormContext();
  const [isShowMiddleName, setShowMiddleName] = useState(false);

  const changeShowMiddleName = () => {
    setShowMiddleName((prev) => !prev);
  };

  return (
    <fieldset>
      <Typography color="text.secondary" fontWeight="bold" mb={3} component="legend" variant="h6">
        Страхователь:
      </Typography>
      <InputWrapper
        LeftInput={
          <CommonTextField control={control} name="firstName" rules={{ required: true }} />
        }
        RightInput={
          <CommonTextField control={control} name="lastName" rules={{ required: true }} />
        }
      />
      <InputWrapper
        LeftInput={
          <FormControlLabel
            control={<Checkbox checked={isShowMiddleName} value={isShowMiddleName} />}
            onChange={changeShowMiddleName}
            label={FORM_FIELD_LABELS.isMiddleName}
          />
        }
        RightInput={
          <AnimatePresence>
            {isShowMiddleName ? (
              <motion.div
                initial={{ opacity: 0, scale: 0.8 }}
                animate={{ opacity: 1, scale: 1 }}
                exit={{ opacity: 0, scale: 0.8 }}
                transition={{ duration: 0.5 }}
              >
                <CommonTextField control={control} name="middleName" rules={{ required: false }} />
              </motion.div>
            ) : null}
          </AnimatePresence>
        }
      />
      <InputWrapper
        LeftInput={
          <CommonDatePicker
            control={control}
            minDate={getNYearsAgoDate(70)}
            maxDate={getNYearsAgoDate(18)}
            label="Дата рождения"
            name="dateOfBirth"
            rules={{ required: true }}
          />
        }
        RightInput={
          <CommonSelectField
            control={control}
            name="gender"
            rules={{ required: true }}
            options={GENDER_OPTIONS}
          />
        }
      />
    </fieldset>
  );
};
