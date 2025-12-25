import { useState } from 'react';
import { useMotionValueEvent, useScroll } from 'framer-motion';

export const useHiddenMenu = () => {
  const [hidden, setHidden] = useState(false);
  const { scrollY } = useScroll();

  useMotionValueEvent(scrollY, 'change', (latest: number) => {
    const previous = scrollY.getPrevious();
    if (latest > previous && latest > 85) {
      setHidden(true);
    } else {
      setHidden(false);
    }
  });

  return hidden;
};
