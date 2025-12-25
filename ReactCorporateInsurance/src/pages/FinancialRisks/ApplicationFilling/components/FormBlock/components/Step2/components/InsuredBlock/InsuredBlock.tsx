import { Checkbox, FormControlLabel, Typography, Switch } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import {
  CommonTextField,
  CommonSelectField,
  CommonDatePicker,
} from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS, GENDER_OPTIONS } from 'shared/ui/FormFields/const';
import { InputWrapper } from '../../../../../../../../../shared/ui/InputWrapper/InputWrapper';
import { AnimatePresence, motion } from 'framer-motion';
import { useState } from 'react';
import { useSetValuesToInsuredBlock } from './hooks/useSetValuesToInsuredBlock';
import { useShowSwitch } from './hooks/useShowSwitch';

export const InsuredBlock = () => {
  const { control, watch, setValue } = useFormContext();
  const [isShowInsuredBlockSwitch, setShowInsuredBlockSwitch] = useState(false);
  const isPolicyHolderInsurer = watch('isPolicyHolderInsurer');
  useSetValuesToInsuredBlock(isPolicyHolderInsurer);
  useShowSwitch(setShowInsuredBlockSwitch);

  const [isShowMiddleName, setShowMiddleName] = useState(false);

  const changeShowMiddleName = () => {
    setShowMiddleName((prev) => !prev);
  };

  const changeShowInsuredBlock = () => {
    setValue('isPolicyHolderInsurer', !isPolicyHolderInsurer);
    // setShowInsuredBlock((prev) => !prev);
  };

  return (
    <>
      <AnimatePresence>
        {isShowInsuredBlockSwitch && (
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
        )}
      </AnimatePresence>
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
              Застрахованный:
            </Typography>
            <InputWrapper
              LeftInput={
                <CommonTextField
                  control={control}
                  name="firstNameOfInsured"
                  rules={{ required: true }}
                  label={FORM_FIELD_LABELS.firstName}
                />
              }
              RightInput={
                <CommonTextField
                  control={control}
                  name="lastNameOfInsured"
                  rules={{ required: true }}
                  label={FORM_FIELD_LABELS.lastName}
                />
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
                <CommonSelectField
                  control={control}
                  name="genderOfInsured"
                  rules={{ required: true }}
                  options={GENDER_OPTIONS}
                  label={FORM_FIELD_LABELS.gender}
                />
              }
              RightInput={
                <CommonDatePicker
                  control={control}
                  label="Дата рождения"
                  name="dateOfBirthOfInsured"
                  rules={{ required: true }}
                />
              }
            />
          </motion.fieldset>
        )}
      </AnimatePresence>
    </>
  );
};
