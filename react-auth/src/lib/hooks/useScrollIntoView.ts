import { useTypedSelector } from 'lib/hooks';
import { useEffect, useMemo } from 'react';

export function useScrollIntoView(ref: React.RefObject<HTMLDivElement>) {
  const { step, authType } = useTypedSelector((s) => s.auth);

  const isActive = useMemo(() => {
    switch (ref.current?.id) {
      case 'company': {
        return authType === 'legal' ? step === 0 : false;
      }
      case 'personal': {
        return authType === 'legal' ? step === 1 : step === 0;
      }
      case 'credentials': {
        return authType === 'legal' ? step === 2 : step === 1;
      }
      default:
        return false;
    }
  }, [step, authType, ref]);

  useEffect(() => {
    if (!isActive) {
      return;
    }

    if (step === 0) {
      ref.current?.scrollIntoView({ behavior: 'instant', inline: 'center' });
      return;
    }

    ref.current?.scrollIntoView({ behavior: 'smooth', inline: 'center' });
  }, [isActive, ref, step]);
}
