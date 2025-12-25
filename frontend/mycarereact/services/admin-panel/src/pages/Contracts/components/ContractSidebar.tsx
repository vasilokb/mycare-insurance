import { Box } from '@mui/material';
import { NavLink } from 'react-router-dom';
import '../../Contracts/styles/travel.css';
import { TRAVEL_CONTRACT_PATH } from '../constants/const';
export const ContractSidebar = () => {
  return (
    <Box component='div' className='sidebar' sx={{ bgcolor: 'background.paper' }}>
      {TRAVEL_CONTRACT_PATH.map((path) => (
        <NavLink
          to={path.path}
          className={({ isActive }) => (isActive ? 'navlink active' : 'navlink')}
          key={path.id}
        >
          {path.title}
        </NavLink>
      ))}
    </Box>
  );
};
