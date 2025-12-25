import { Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { CommonTextField } from 'shared/ui/FormFields/FormFields';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { type FC, useState } from 'react';
import { AnimatePresence, motion } from 'framer-motion';
import { useShowBlock } from 'shared/hooks/useShowBlock';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';

type Props = {
  watchedFieldsArrForMount: string[];
};

export const AddressBlock: FC<Props> = ({ watchedFieldsArrForMount }) => {
  const [isShowBlock, setShowBlock] = useState(false);
  const { control } = useFormContext();

  useShowBlock(setShowBlock, watchedFieldsArrForMount);

  return (
    <AnimatePresence>
      {isShowBlock && (
        <motion.fieldset
          key="AddressBlock"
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
            Адрес регистрации застрахованного
          </Typography>
          <InputWrapper
            LeftInput={
              <CommonTextField
                control={control}
                name="region"
                rules={{ required: true }}
                label={FORM_FIELD_LABELS.region}
              />
            }
            RightInput={
              <CommonTextField
                control={control}
                name="city"
                rules={{ required: true }}
                label={FORM_FIELD_LABELS.city}
              />
            }
          />
          <InputWrapper
            LeftInput={
              <CommonTextField
                control={control}
                name="district"
                rules={{ required: false }}
                label={FORM_FIELD_LABELS.district}
              />
            }
            RightInput={
              <CommonTextField
                control={control}
                name="street"
                rules={{ required: true }}
                label={FORM_FIELD_LABELS.street}
              />
            }
          />

          <InputWrapper
            LeftInput={
              <CommonTextField
                control={control}
                name="houseNumber"
                rules={{ required: true }}
                label={FORM_FIELD_LABELS.houseNumber}
              />
            }
            RightInput={
              <CommonTextField
                control={control}
                name="buildNumber"
                rules={{ required: false }}
                label={FORM_FIELD_LABELS.buildNumber}
              />
            }
          />
          <InputWrapper
            LeftInput={
              <CommonTextField
                control={control}
                name="apartNumber"
                rules={{ required: false }}
                label={FORM_FIELD_LABELS.apartNumber}
              />
            }
          />
        </motion.fieldset>
      )}
    </AnimatePresence>
  );
};
