import { FC, useState } from 'react';
import { Typography, Button } from '@mui/material';
import EditIcon from '@mui/icons-material/Edit';
import SaveIcon from '@mui/icons-material/Save';
import CancelIcon from '@mui/icons-material/Cancel';

import UserProfileTabs from '../../widgets/UserProfileTabs';
import { profileTabs } from '../../entities/user';

const Profile: FC = () => {
  const [isEditMode, setIsEditMode] = useState<boolean>(false);
  const [activeTab, setActiveTab] = useState(profileTabs[0]?.to);

  return (
    <>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <Typography variant='h3'>Профиль</Typography>
        {activeTab !== 'settings' &&
          (!isEditMode ? (
            <Button variant='contained' startIcon={<EditIcon />} onClick={() => setIsEditMode(true)}>
              Изменить
            </Button>
          ) : (
            <div style={{ display: 'flex', gap: '8px' }}>
              <Button
                variant='outlined'
                startIcon={<CancelIcon />}
                onClick={() => setIsEditMode(false)}
              >
                Отменить
              </Button>
              <Button variant='contained' startIcon={<SaveIcon />} onClick={() => setIsEditMode(false)}>
                Сохранить
              </Button>
            </div>
          ))}
      </div>
      <br />
      <UserProfileTabs isEditMode={isEditMode} activeTab={activeTab} setActiveTab={setActiveTab} />
    </>
  );
};

export default Profile;
