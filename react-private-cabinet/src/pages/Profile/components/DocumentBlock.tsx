import type { Control } from 'react-hook-form';
import { CommonDatePicker, CommonTextField } from './UI';
import { Button, Typography } from '@mui/material';
import { createPortal } from 'react-dom';
import { NewDocument } from './Dialog/NewDocument';
import { useContext } from 'react';
import { DialogContext } from 'components/DialogProvider';
import { DialogAcceptor } from 'components/DialogAcceptor';
import { Wrapper } from 'components/UI/elements';
import s from './styles/block.module.css';

type Props = {
  control: Control;
  openDialog: () => void;
  isDialogOpen: boolean;
};

const Block = ({ control, openDialog, isDialogOpen }: Props) => {
  const { dialogRef } = useContext(DialogContext);

  return (
    <>
      <Wrapper component="section" className={s.block}>
        <header className={s.header}>
          <Typography variant="h4">Паспортные данные</Typography>
        </header>
        <header className={s.form}>
          <CommonTextField control={control} name="documentSeries" />
          <CommonTextField control={control} name="documentNumber" />
          <Wrapper className={s.dates}>
            <CommonDatePicker control={control} name="issuedDate" />
            <CommonDatePicker control={control} name="documentDuration" />
          </Wrapper>
          <Wrapper component="footer">
            <Button role="button" variant="contained" onClick={openDialog}>
              У меня новый паспорт
            </Button>
          </Wrapper>
        </header>
      </Wrapper>
      {isDialogOpen && createPortal(<NewDocument />, dialogRef.current)}
    </>
  );
};

export const DocumentBlock = DialogAcceptor(Block);
