import { Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import {
  DatePickerForEndDateOfInsurance,
  DatePickerWithFuture,
} from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { useState } from 'react';
import { getDateNDaysAfterDate } from 'shared/utils/Date/dateUtils';
import { useShowBlock } from 'shared/hooks/useShowBlock';
import { AnimatePresence, motion } from 'framer-motion';
import { useHandleWatchInsuranceStartDate } from './hooks/useHandleWatchInsuranceStartDate';

export const InsurancePeriod = () => {
  const { control, watch, setValue } = useFormContext();

  const [isShowBlock, setShowBlock] = useState(false);

  useShowBlock(setShowBlock, ['documentNum', 'nameFacilityIssued', 'dateIssuedDocument']);
  const watchInsuranceStartDate = watch('insuranceStartDate');

  useHandleWatchInsuranceStartDate({ setValue, watchInsuranceStartDate });

  return (
    <AnimatePresence>
      {isShowBlock && (
        <motion.fieldset
          key="InsurancePeriod"
          initial={{ opacity: 0, translateY: 50 }}
          animate={{ opacity: 1, translateY: 0 }}
          exit={{ opacity: 0, translateY: 50 }}
          transition={{ duration: 0.5, type: 'tween', ease: 'easeIn' }}
        >
          <Typography
            color="text.secondary"
            fontWeight="bold"
            mb={3}
            component="legend"
            variant="h6"
          >
            Срок страхования:
          </Typography>

          <InputWrapper
            LeftInput={
              <DatePickerWithFuture
                control={control}
                minDate={getDateNDaysAfterDate(new Date(), 14)}
                label={FORM_FIELD_LABELS.insuranceStartDate}
                name="insuranceStartDate"
                rules={{ required: true }}
              />
            }
            RightInput={
              <DatePickerForEndDateOfInsurance
                control={control}
                label={FORM_FIELD_LABELS.insuranceEndDate}
                name="insuranceEndDate"
                isDisabled={true}
              />
            }
          />
        </motion.fieldset>
      )}
    </AnimatePresence>
  );
};
