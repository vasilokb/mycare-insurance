import { Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { type FC, useState } from 'react';
import { AnimatePresence, motion } from 'framer-motion';
import { useShowBlock } from 'shared/hooks/useShowBlock';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
import { Input } from '@packages/shared/src/components';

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
          key='AddressBlock'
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
            Адрес регистрации застрахованного
          </Typography>
          <InputWrapper
            LeftInput={<Input control={control} name='region' rules={{ required: true }} />}
            RightInput={<Input control={control} name='city' rules={{ required: true }} />}
          />
          <InputWrapper
            LeftInput={<Input control={control} name='district' rules={{ required: false }} />}
            RightInput={<Input control={control} name='street' rules={{ required: true }} />}
          />

          <InputWrapper
            LeftInput={<Input control={control} name='houseNumber' rules={{ required: true }} />}
            RightInput={<Input control={control} name='buildNumber' rules={{ required: false }} />}
          />
          <InputWrapper
            LeftInput={<Input control={control} name='apartNumber' rules={{ required: false }} />}
          />
        </motion.fieldset>
      )}
    </AnimatePresence>
  );
};
