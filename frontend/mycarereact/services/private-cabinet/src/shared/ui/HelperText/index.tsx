import { FC } from 'react';
import { Box } from '@mui/material';
import { motion } from 'framer-motion';
import LightbulbOutlinedIcon from '@mui/icons-material/LightbulbOutlined';
import CloseIcon from '@mui/icons-material/Close';

interface HelperTextProps {
  text: string;
  type: 'hint' | 'error';
}

const HelperText: FC<HelperTextProps> = ({ text, type }) => {
  const isError = type === 'error';
  const color = isError ? '#d32f2f' : '#4caf50';
  const Icon = isError ? CloseIcon : LightbulbOutlinedIcon;

  return (
    <Box
      component={motion.div}
      initial={{ y: -6, opacity: 0 }}
      animate={{ y: 0, opacity: 1 }}
      exit={{ y: -4, opacity: 0 }}
      transition={{ duration: 0.16 }}
      sx={{ display: 'flex', alignItems: 'center', gap: 0.5 }}
    >
      <Icon sx={{ fontSize: 18, color }} />
      <span style={{ color }}>{text}</span>
    </Box>
  );
};

export default HelperText;
