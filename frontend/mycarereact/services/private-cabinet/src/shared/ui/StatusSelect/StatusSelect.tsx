import { FC } from 'react';
import { FormControl, Select, MenuItem } from '@mui/material';
import CheckOutlinedIcon from '@mui/icons-material/CheckOutlined';
import { TStatus } from 'shared/types';
import { statusConfig } from 'shared/utils/helpers/statusConfig';

interface StatusSelectProps {
  currentStatus: TStatus;
  setCurrentStatus: (status: TStatus) => void;
  colors: { backgroundColor: string; border: string; textColor: string };
}

const StatusSelect: FC<StatusSelectProps> = ({ currentStatus, setCurrentStatus, colors }) => (
  <FormControl
    variant='outlined'
    sx={{
      minWidth: 120,
      '& .MuiOutlinedInput-notchedOutline': { border: 'none' },
      '& .MuiOutlinedInput-root': {
        '&:hover .MuiOutlinedInput-notchedOutline': { border: 'none' },
        '&.Mui-focused .MuiOutlinedInput-notchedOutline': { border: 'none' },
      },
    }}
  >
    <Select
      value={currentStatus}
      onChange={(e) => setCurrentStatus(e.target.value as TStatus)}
      renderValue={(selected) => selected}
      sx={{
        px: 2,
        py: 1,
        borderRadius: 2,
        bgcolor: colors.backgroundColor,
        border: `1px solid ${colors.border}`,
        display: 'flex',
        alignItems: 'space-between',
        cursor: 'pointer',
        minWidth: 120,
        maxHeight: 40,
        fontWeight: 500,
        color: colors.textColor,
        '& .MuiSelect-icon': { display: '' },
      }}
      MenuProps={{
        slotProps: {
          paper: {
            sx: { borderRadius: 2, boxShadow: 'none', mt: 1 },
          },
        },
      }}
    >
      {Object.keys(statusConfig).map((status) => (
        <MenuItem
          key={status}
          value={status}
          sx={{
            display: 'flex',
            justifyContent: 'space-between',
            alignItems: 'center',
            borderRadius: 2,
            '&:hover': { color: 'rgb(0,0,0)', backgroundColor: '#f3f3f5' },
            '&.Mui-selected': { color: 'rgb(0,0,0)', backgroundColor: '#ffffff' },
            '&.Mui-selected:hover': { color: 'rgb(0,0,0)', backgroundColor: '#f3f3f5' },
          }}
        >
          {status}
          {currentStatus === status && <CheckOutlinedIcon sx={{ fontSize: 16, ml: 1 }} />}
        </MenuItem>
      ))}
    </Select>
  </FormControl>
);

export default StatusSelect;
