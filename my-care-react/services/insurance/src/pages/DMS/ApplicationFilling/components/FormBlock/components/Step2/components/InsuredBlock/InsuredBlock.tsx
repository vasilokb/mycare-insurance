import { Checkbox, FormControlLabel, Switch, Typography } from '@mui/material';
import { AnimatePresence, motion } from 'framer-motion';
import { useState } from 'react';
import { useFormContext } from 'react-hook-form';
import {
  CommonDatePicker,
  CommonSelectField,
  CommonTextField,
} from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS, GENDER_OPTIONS } from 'shared/ui/FormFields/const';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { useSetValuesToInsuredBlock } from './hooks/useSetValuesToInsuredBlock';

export const InsuredBlock = () => {
  const { control, watch, setValue } = useFormContext();
  const isPolicyHolderInsurer = watch('isPolicyHolderInsurer');
  useSetValuesToInsuredBlock(isPolicyHolderInsurer);

  const [isShowMiddleName, setShowMiddleName] = useState(true);

  const changeShowMiddleName = () => {
    setShowMiddleName((prev) => !prev);
  };

  const changeShowInsuredBlock = () => {
    setValue('isPolicyHolderInsurer', !isPolicyHolderInsurer);
    // setShowInsuredBlock((prev) => !prev);
  };

  return (
    <>
      <motion.div
        key="InsuredBlock"
        initial={{ opacity: 0, translateY: 50 }}
        animate={{ opacity: 1, translateY: 0 }}
        exit={{ opacity: 0, translateY: 50 }}
        transition={{ duration: 0.5, type: 'tween', ease: 'easeIn' }}
      >
        <FormControlLabel
          control={<Switch color="secondary" />}
          onChange={changeShowInsuredBlock}
          label={FORM_FIELD_LABELS.IAmInsured}
          sx={{ marginBottom: '30px' }}
        />
      </motion.div>

      <AnimatePresence>
        {!isPolicyHolderInsurer && (
          <motion.fieldset
            initial={{ opacity: 0, translateY: 50 }}
            animate={{ opacity: 1, translateY: 0 }}
            transition={{ duration: 0.5, type: 'tween', ease: 'easeIn' }}
          >
            <Typography
              color="text.secondary"
              fontWeight="bold"
              mb={3}
              component="legend"
              variant="h6"
            >
              Застрахованный
            </Typography>
            <InputWrapper
              LeftInput={
                <CommonTextField
                  control={control}
                  name="lastNameOfInsured"
                  rules={{ required: true }}
                  label={FORM_FIELD_LABELS.lastName}
                />
              }
              RightInput={
                <CommonTextField
                  control={control}
                  name="firstNameOfInsured"
                  rules={{ required: true }}
                  label={FORM_FIELD_LABELS.firstName}
                />
              }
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
                isShowMiddleName ? (
                  <motion.div
                    initial={{ opacity: 0, scale: 0.8 }}
                    animate={{ opacity: 1, scale: 1 }}
                    transition={{ duration: 0.5, type: 'tween', ease: 'easeIn' }}
                  >
                    <CommonTextField
                      control={control}
                      name="middleNameOfInsured"
                      rules={{ required: false }}
                      label={FORM_FIELD_LABELS.middleName}
                    />
                  </motion.div>
                ) : null
              }
            />
            <InputWrapper
              LeftInput={
                <CommonDatePicker
                  control={control}
                  label="Дата рождения"
                  name="dateOfBirthOfInsured"
                  rules={{ required: true }}
                />
              }
              RightInput={
                <CommonSelectField
                  control={control}
                  name="genderOfInsured"
                  rules={{ required: true }}
                  options={GENDER_OPTIONS}
                  label={FORM_FIELD_LABELS.gender}
                />
              }
            />
          </motion.fieldset>
        )}
      </AnimatePresence>
    </>
  );
};
