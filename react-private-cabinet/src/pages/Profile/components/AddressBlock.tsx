import { Control } from 'react-hook-form';
import { CommonTextField } from './UI';
import { useContext } from 'react';
import { createPortal } from 'react-dom';
import { NewAddress } from './Dialog/NewAddress';
import { Button, Typography } from '@mui/material';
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
      <Wrapper component="section" className={s.section}>
        <header className={s.header}>
          <Typography variant="h4">Адрес</Typography>
        </header>
        <main className={s.form}>
          <CommonTextField control={control} name="registrationAddress" />
          <CommonTextField control={control} name="livingAddress" />
          <footer>
            <Button role="button" variant="contained" onClick={openDialog}>
              У меня новый адрес
            </Button>
          </footer>
        </main>
      </Wrapper>
      {isDialogOpen && createPortal(<NewAddress />, dialogRef.current)}
    </>
  );
};

export const AddressBlock = DialogAcceptor(Block);
