import { FC, useState } from 'react';
import { Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { AnimatePresence, motion } from 'framer-motion';

import { CommonDatePicker, InputWrapper } from 'shared/ui';
import { FORM_FIELD_LABELS } from 'shared/ui/FormFields/const';
import { useShowBlock } from 'shared/hooks/useShowBlock';
import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';
import { Input } from '@packages/shared/src/components';

type Props = {
  watchedFieldsArrForMount: string[];
};

export const PassportDataBlock: FC<Props> = ({ watchedFieldsArrForMount }) => {
  const { control } = useFormContext();
  const [isShowBlock, setShowBlock] = useState(false);

  useShowBlock(setShowBlock, watchedFieldsArrForMount);

  return (
    <div>
      <AnimatePresence>
        {isShowBlock && (
          <motion.fieldset
            key='PassportDataBlock'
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
              Паспортные данные
            </Typography>
            <InputWrapper
              LeftInput={
                <Input control={control} name='nameFacilityIssued' rules={{ required: true }} />
              }
              RightInput={
                <Input
                  control={control}
                  name='documentNum'
                  rules={{ required: true }}
                  onlyUpperCase
                />
              }
            />
            <InputWrapper
              LeftInput={
                <CommonDatePicker
                  minDate={getNYearsAgoDate(27)}
                  maxDate={new Date()}
                  control={control}
                  label={FORM_FIELD_LABELS.dateIssuedDocument}
                  name='dateIssuedDocument'
                  rules={{ required: true }}
                />
              }
            />
          </motion.fieldset>
        )}
      </AnimatePresence>
    </div>
  );
};
