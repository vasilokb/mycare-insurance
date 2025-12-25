import { Box, Tab, Tabs, Typography } from '@mui/material';
import { SidePanel } from 'components/SidePanel';
import { type ChangeEvent, useEffect, useRef, useState } from 'react';
import { Outlet, useLocation, useParams, useSearchParams } from 'react-router-dom';
import { personalRoutes } from 'router/routes';
import type { Tab as TabType } from 'router/routeTypes';
import { QueryClient, QueryClientProvider } from '@tanstack/react-query';
import { ReactQueryDevtools } from '@tanstack/react-query-devtools';
import { DialogProvider } from 'components/DialogProvider';
import { MaterialProvider, ModeProvider } from 'components/MaterialProvider';
import { Wrapper } from 'components/UI/elements';
import s from './styles/layout.module.css';

const queryClient = new QueryClient();

export const Layout = () => {
  const { pathname } = useLocation();
  const params = useParams();
  const dialogRef = useRef<HTMLDialogElement>(null);

  const rootPath = pathname.split('/')[1];
  if (!(rootPath in personalRoutes)) {
    return <>Page does not exist</>;
  }
  const { label, tabs } = personalRoutes[rootPath];

  return (
    <QueryClientProvider client={queryClient}>
      <ModeProvider>
        <MaterialProvider>
          <dialog ref={dialogRef} className={s.dialog} />
          <Wrapper className={s.container}>
            <SidePanel />
            <Box component="section" className={s.section} sx={{ bgcolor: 'background.default' }}>
              <Box component="header" className={s.header} sx={{ bgcolor: 'background.paper' }}>
                <Typography variant="h3" sx={{ color: 'text.primary' }}>
                  {label}
                </Typography>
                {Object.keys(params).length === 0 && <NavTabs tabs={tabs} />}
              </Box>
              <main className={s.main}>
                <DialogProvider ref={dialogRef}>
                  <Outlet />
                </DialogProvider>
              </main>
            </Box>
          </Wrapper>
        </MaterialProvider>
      </ModeProvider>
      <ReactQueryDevtools />
    </QueryClientProvider>
  );
};

// TODO Extract to UI

type Props = {
  tabs: TabType[];
};

const NavTabs = ({ tabs }: Props) => {
  const [activeTab, setActiveTab] = useState(0);
  const [, setSearchParams] = useSearchParams();

  useEffect(() => {
    if (!tabs) {
      return;
    }
    setSearchParams(`?tab=${tabs[activeTab].tab}`);
  }, [activeTab, tabs, setSearchParams]);

  const handleTabChange = (e: ChangeEvent, newValue: number) => {
    setActiveTab(newValue);
  };

  return (
    <Tabs value={activeTab} onChange={handleTabChange}>
      {tabs?.map(({ label, tab }) => <Tab key={tab} label={label} />)}
    </Tabs>
  );
};
