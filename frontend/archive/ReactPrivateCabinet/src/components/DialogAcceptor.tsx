import { useContext, useEffect, useState } from 'react';
import { DialogContext } from './DialogProvider';

type Props =
  | { [key: string]: unknown }
  | {
      openDialog: () => void;
      isDialogOpen: boolean;
    };

export const DialogAcceptor = (Component: (props: Props) => JSX.Element) =>
  function WrappedComponent(props: Props) {
    const {
      handlers: [handleOpen],
      isDialogOpen,
    } = useContext(DialogContext);

    const [isOpen, setIsOpen] = useState(false);

    useEffect(() => {
      if (isDialogOpen) {
        return;
      }
      setIsOpen(false);
    }, [isDialogOpen]);

    const handleDialog = () => {
      setIsOpen(true);
      handleOpen();
    };

    return <Component {...props} openDialog={handleDialog} isDialogOpen={isOpen} />;
  };
