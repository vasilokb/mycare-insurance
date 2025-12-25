import { Box } from '@mui/material';
import { ContractSidebar } from './components/ContractSidebar';
// import { Outlet } from 'react-router';

export const ContractsPage = () => {
  return (
    <Box component="div" bgcolor="background.paper" display="flex" width="100%" height="100%">
      <ContractSidebar />
      {/* <Outlet /> */}
    </Box>
  );
};
