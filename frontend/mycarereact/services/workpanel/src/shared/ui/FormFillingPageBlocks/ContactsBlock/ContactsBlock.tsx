import { FC, useState } from 'react';
import { useFormContext } from 'react-hook-form';
import { Typography } from '@mui/material';
import { AnimatePresence, motion } from 'framer-motion';

import { CommonTextField, PhoneNumberField, InputWrapper } from 'shared/ui';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { useShowBlock } from 'shared/hooks/useShowBlock';

type Props = {
  watchedFieldsArrForMount: string[];
};

export const ContactsBlock: FC<Props> = ({ watchedFieldsArrForMount }) => {
  const { control } = useFormContext();
  const [isShowBlock, setShowBlock] = useState(false);

  useShowBlock(setShowBlock, watchedFieldsArrForMount);

  return (
    <div>
      <AnimatePresence>
        {isShowBlock && (
          <motion.fieldset
            key='ContactsBlock'
            initial={{ opacity: 0, translateY: 50 }}
            animate={{ opacity: 1, translateY: 0 }}
            exit={{ opacity: 0, translateY: 50 }}
            transition={{ duration: 0.5, type: 'tween', ease: 'easeIn' }}
          >
            <Typography
              color='text.secondary'
              fontWeight='bold'
              mb={3}
              component='legend'
              variant='h6'
            >
              Контактные данные
            </Typography>
            <InputWrapper
              LeftInput={
                <CommonTextField
                  control={control}
                  name='email'
                  rules={{ required: true }}
                  label={FORM_FIELD_LABELS.email}
                />
              }
              RightInput={
                <PhoneNumberField
                  control={control}
                  name='phoneNumber'
                  rules={{ required: true }}
                  label={FORM_FIELD_LABELS.phoneNumber}
                />
              }
            />
          </motion.fieldset>
        )}
      </AnimatePresence>
    </div>
  );
};
