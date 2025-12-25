import { Box } from '@mui/material';
import { useState } from 'react';
import { AutoAlicationIndividuals } from '../components/Auto/AutoAlicationIndividuals';
import { HouseAlicationIndividuals } from '../components/Property/HouseAlicationIndividuals';
import { TravelAlicationIndividuals } from '../components/Travel/TravelAlicationIndividuals';
import { TAutocompleteOption } from '../types/types';
import { СonstructionWorkIndividuals } from '../components/Risks/СonstructionWorkIndividuals';
import { DMSAlicationIndividuals } from '../components/DMS/DMSAlicationIndividuals';
import { AdminPanel } from 'pages/AdminPanel/AdminPanel';
import styles from '../../AdminPanel/styles.module.css';
import SearchInput from 'pages/AdminPanel/components/Forms/SearchInput';
import DropdownInput from 'pages/AdminPanel/components/Forms/DropdownInput';
import { STATUS_OPTIONS, SORTING_OPTIONS, PROFILE_TABS } from '../constants/const';
import TabList from 'pages/Profile/TabList';
import { СargoAlicationIndividuals } from '../components/Risks/СargoAlicationIndividuals';
import { CommercialAlicationIndividuals } from '../components/Property/CommercialAlicationIndividuals';
import { BuildingAlicationIndividuals } from '../components/Property/BuildingAlicationIndividuals';
import { FlatAlicationIndividuals } from '../components/Property/FlatAlicationIndividuals';
import { AviationAlicationIndividuals } from '../components/Aviation/AviationAlicationIndividuals';

export const ApplicationsIndividuals = () => {
  const [activeTab, setActiveTab] = useState(PROFILE_TABS[0]?.to);
  const [, setSelectedOption] = useState<TAutocompleteOption | null>(null);
  const [activeSubTab, setActiveSubTab] = useState<string | null>(null);

  const handleOptionChange = (value: TAutocompleteOption | null) => {
    setSelectedOption(value);
  };

  return (
    <AdminPanel>
      <Box
        sx={{
          bgcolor: 'background.paper',
          width: '100%',
          position: 'relative',
          minHeight: '1000px',
        }}
      >
        <div className={styles.content}>
          <TabList
            activeTab={activeTab}
            setActiveTab={setActiveTab}
            setActiveSubTab={setActiveSubTab}
            tabs={PROFILE_TABS}
          />
          <br />
          <div className={styles.forms}>
            <div className={styles.dropdownInputs}>
              <DropdownInput
                options={STATUS_OPTIONS}
                label='Статус заявки'
                onChange={handleOptionChange}
              />
              <DropdownInput
                options={SORTING_OPTIONS}
                label='Сортировка'
                onChange={handleOptionChange}
              />
            </div>
            <SearchInput
              width='250px'
              placeholder='Клиент...'
              position='end'
              adornment='endAdornment'
            />
          </div>
          <div className={styles.content}>
            {activeTab === PROFILE_TABS[0].to && <>финансы</>}
            {activeTab === PROFILE_TABS[1].to && <DMSAlicationIndividuals key='dms' />}
            {activeTab === PROFILE_TABS[2].to && <AutoAlicationIndividuals key='auto' />}
            {activeTab === PROFILE_TABS[3].to && activeSubTab === 'constructionWork' && (
              <СonstructionWorkIndividuals key='constructionWork' />
            )}
            {activeTab === PROFILE_TABS[3].to && activeSubTab === 'cargo' && (
              <СargoAlicationIndividuals key='cargo' />
            )}
            {activeTab === PROFILE_TABS[4].to && activeSubTab === 'house' && (
              <HouseAlicationIndividuals key='house' />
            )}
            {activeTab === PROFILE_TABS[4].to && activeSubTab === 'apartment' && (
              <FlatAlicationIndividuals key='apartment' />
            )}
            {activeTab === PROFILE_TABS[4].to && activeSubTab === 'commercialAlication' && (
              <CommercialAlicationIndividuals key='commercialAlication' />
            )}
            {activeTab === PROFILE_TABS[4].to && activeSubTab === 'buildings' && (
              <BuildingAlicationIndividuals key='buildings' />
            )}
            {activeTab === PROFILE_TABS[5].to && activeSubTab === 'travel' && (
              <TravelAlicationIndividuals key='travel' />
            )}
            {activeTab === PROFILE_TABS[5].to && activeSubTab === 'aviation' && (
              <AviationAlicationIndividuals key='aviation' />
            )}
          </div>
        </div>
      </Box>
    </AdminPanel>
  );
};
