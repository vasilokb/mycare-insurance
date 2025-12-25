import { Checkbox, FormControlLabel, Typography } from '@mui/material';
import { CommonDatePicker } from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS, GENDER_OPTIONS } from 'shared/ui/FormFields/const';
import { useFormContext } from 'react-hook-form';
import { useState } from 'react';
import { AnimatePresence, motion } from 'framer-motion';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';
import { CommonSelectField, Input } from '@packages/shared/src/components';

export const PolicyholderBlock = () => {
  const { control } = useFormContext();
  const [isShowMiddleName, setShowMiddleName] = useState(true);

  const changeShowMiddleName = () => {
    setShowMiddleName((prev) => !prev);
  };

  return (
    <fieldset>
      <Typography color='text.secondary' fontWeight='bold' mb={3} component='legend' variant='h6'>
        Страхователь
      </Typography>
      <InputWrapper
        LeftInput={<Input control={control} name='lastName' rules={{ required: true }} />}
        RightInput={<Input control={control} name='firstName' rules={{ required: true }} />}
      />
      <InputWrapper
        LeftInput={
          <FormControlLabel
            control={<Checkbox checked={!isShowMiddleName} value={!isShowMiddleName} />}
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
                <Input control={control} name='middleName' rules={{ required: false }} />
              </motion.div>
            ) : null}
          </AnimatePresence>
        }
      />
      <InputWrapper
        LeftInput={
          <CommonSelectField
            control={control}
            rules={{ required: true }}
            options={GENDER_OPTIONS}
            name='gender'
            label={FORM_FIELD_LABELS.gender}
          />
        }
        RightInput={
          <CommonDatePicker
            control={control}
            minDate={getNYearsAgoDate(70)}
            maxDate={getNYearsAgoDate(18)}
            label={FORM_FIELD_LABELS.dateOfBirth}
            name='dateOfBirth'
            rules={{ required: true }}
          />
        }
      />
    </fieldset>
  );
};
