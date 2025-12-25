import { type MutableRefObject, createContext, forwardRef, useState } from 'react';

export const DialogContext = createContext<{
  handlers: (() => void)[];
  isDialogOpen: boolean;
  dialogRef: MutableRefObject<HTMLDialogElement>;
}>(null);

type Props = {
  children: React.ReactElement;
};

export const DialogProvider = forwardRef<HTMLDialogElement, Props>(function Component(
  { children },
  ref
) {
  const [isOpen, setIsOpen] = useState(false);
  const dialogRef = ref as MutableRefObject<HTMLDialogElement>;

  const handleOpen = () => {
    setIsOpen(true);
    dialogRef.current.showModal();
  };

  const handleClose = () => {
    setIsOpen(false);
    dialogRef.current.close();
  };

  const contextValue = {
    handlers: [handleOpen, handleClose],
    isDialogOpen: isOpen,
    dialogRef,
  };

  return <DialogContext.Provider value={contextValue}>{children}</DialogContext.Provider>;
});
