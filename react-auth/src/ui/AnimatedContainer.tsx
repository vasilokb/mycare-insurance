import { FC, memo, ReactNode } from 'react';
import { AnimatePresence, motion } from 'framer-motion';

interface IProps {
  children: ReactNode;
  direction?: 'x' | 'y';
}

const AnimatedContainer: FC<IProps> = ({ children, direction = 'x' }) => {
  return (
    <AnimatePresence>
      <motion.div
        initial={{ [direction]: direction === 'x' ? -100 : 100, opacity: 0 }}
        exit={{ [direction]: direction === 'x' ? 100 : -100, opacity: 0 }}
        animate={{ [direction]: 0, opacity: 1 }}
      >
        {children}
      </motion.div>
    </AnimatePresence>
  );
};

export default memo(AnimatedContainer);
