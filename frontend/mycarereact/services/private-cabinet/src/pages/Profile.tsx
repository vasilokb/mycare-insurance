import { FC, useState } from 'react';
import { Typography, Button, Snackbar, Alert } from '@mui/material';
import { motion } from 'framer-motion';
import EditIcon from '@mui/icons-material/Edit';
import SaveIcon from '@mui/icons-material/Save';
import CancelIcon from '@mui/icons-material/Cancel';

import { UserProfileTabs } from 'widgets';
import { profileTabs } from 'entities/user';

const Profile: FC = () => {
  const [isEditMode, setIsEditMode] = useState<boolean>(false);
  const [activeTab, setActiveTab] = useState(profileTabs[0]?.to);
  const [isFormValid, setIsFormValid] = useState<boolean>(true);
  const [showValidationError, setShowValidationError] = useState<boolean>(false);

  const handleSave = () => {
    const handlers = window.__userPersonalInfoHandlers;
    if (handlers && handlers.save) {
      handlers.save();
      if (isFormValid) {
        setIsEditMode(false);
      } else {
        setShowValidationError(true);
      }
    } else {
      setIsEditMode(false);
    }
  };

  const handleCancel = () => {
    const handlers = window.__userPersonalInfoHandlers;
    if (handlers && handlers.cancel) {
      handlers.cancel();
    }
    setIsEditMode(false);
  };

  return (
    <>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <Typography variant='h3'>Профиль</Typography>
        {activeTab !== 'settings' &&
          (!isEditMode ? (
            <motion.div
              whileHover={{ scale: 1.03 }}
              whileTap={{ scale: 0.98 }}
              style={{ display: 'inline-block' }}
            >
              <Button
                variant='contained'
                startIcon={<EditIcon />}
                onClick={() => setIsEditMode(true)}
              >
                Изменить
              </Button>
            </motion.div>
          ) : (
            <div style={{ display: 'flex', gap: '8px' }}>
              <motion.div
                whileHover={{ scale: 1.03 }}
                whileTap={{ scale: 0.98 }}
                style={{ display: 'inline-block' }}
              >
                <Button variant='outlined' startIcon={<CancelIcon />} onClick={handleCancel}>
                  Отменить
                </Button>
              </motion.div>

              <motion.div
                whileHover={{ scale: 1.02 }}
                whileTap={{ scale: 0.98 }}
                style={{ display: 'inline-block' }}
              >
                <Button
                  variant='contained'
                  startIcon={<SaveIcon />}
                  onClick={handleSave}
                  disabled={!isFormValid}
                >
                  Сохранить
                </Button>
              </motion.div>
            </div>
          ))}
      </div>
      <br />
      <UserProfileTabs
        isEditMode={isEditMode}
        activeTab={activeTab}
        setActiveTab={setActiveTab}
        onValidationChange={setIsFormValid}
      />

      <Snackbar
        open={showValidationError}
        autoHideDuration={6000}
        onClose={() => setShowValidationError(false)}
        anchorOrigin={{ vertical: 'top', horizontal: 'center' }}
      >
        <Alert
          onClose={() => setShowValidationError(false)}
          severity='error'
          sx={{ width: '100%' }}
        >
          Пожалуйста, исправьте ошибки в форме перед сохранением
        </Alert>
      </Snackbar>
    </>
  );
};

export default Profile;
