import { FC, memo, useEffect, useRef, useState } from 'react';
import { Button, ButtonProps } from '@mui/material';

interface IProps extends ButtonProps {
  ms?: number;
}

const TimerButton: FC<IProps> = ({ ms = 60, ...props }) => {
  const [disabledFor, setDisabledFor] = useState<number>(0);
  const timer = useRef(null);

  const clearTimer = () => {
    clearInterval(timer.current);
  };

  useEffect(() => {
    if (disabledFor === 0) return clearTimer;

    timer.current = setInterval(() => {
      setDisabledFor((prev) => prev - 1);
    }, 1000);

    return clearTimer;
  }, [disabledFor]);

  return (
    <Button
      {...props}
      onClick={(e) => {
        setDisabledFor(ms);
        props?.onClick(e);
      }}
      disabled={props?.disabled ?? disabledFor > 0}
    >
      {disabledFor === 0 ? props.children : `Еще раз через ${disabledFor}`}
    </Button>
  );
};

export default memo(TimerButton);
