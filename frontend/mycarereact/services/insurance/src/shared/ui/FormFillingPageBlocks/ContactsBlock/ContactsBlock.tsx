import { Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { FC, useState } from 'react';
import { useShowBlock } from 'shared/hooks/useShowBlock';
import { AnimatePresence, motion } from 'framer-motion';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { Input, PhoneNumberField } from '@packages/shared/src/components';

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
              LeftInput={<Input control={control} name='email' rules={{ required: true }} />}
              RightInput={
                <PhoneNumberField control={control} name='phoneNumber' rules={{ required: true }} />
              }
            />
          </motion.fieldset>
        )}
      </AnimatePresence>
    </div>
  );
};
