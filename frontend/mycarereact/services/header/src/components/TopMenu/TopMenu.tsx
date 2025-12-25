import * as React from 'react';
import {
  AppBar,
  Toolbar,
  Typography,
  IconButton,
  Box,
  MenuItem,
  Menu,
  Button,
  ListItemIcon,
  ListItemText,
} from '@mui/material';
import useMediaQuery from '@mui/material/useMediaQuery';
import { useThemeMode } from '@packages/shared/src/providers';
import ChevronDown from '/public/icons/chevron-down.svg';
import Sun from '/public/icons/sun.svg';
import LocalPhoneIcon from '@mui/icons-material/LocalPhone';
import Brightness4Icon from '@mui/icons-material/Brightness4';
import Brightness7Icon from '@mui/icons-material/Brightness7';
import styles from './TopMenu.module.scss';
import ClientsButtons from 'components/ClientsButtons';

// Enum для тем
enum ThemeMode {
  LIGHT = 'light',
  DARK = 'dark',
}

// Enum для языков
enum Language {
  RUS = 'RUS',
  BY = 'BY',
}

// Отображаемые названия языков
const LANGUAGE_NAMES = {
  [Language.RUS]: 'Русский (RUS)',
  [Language.BY]: 'Белорусский (BY)',
} as const;

type Props = {
  setPrivateClient: React.Dispatch<React.SetStateAction<boolean>>;
  isPrivateClient: boolean;
};

export const TopMenu: React.FC<Props> = ({ setPrivateClient, isPrivateClient }) => {
  const isMobile = useMediaQuery('(min-width:600px)');
  const isTablet = useMediaQuery('(min-width:900px)');
  const { mode, toggleColorMode } = useThemeMode();
  const [language, setLanguage] = React.useState<Language>(Language.RUS);

  // Состояния для меню
  const [contactsAnchorEl, setContactsAnchorEl] = React.useState<null | HTMLElement>(null);
  const [themeAnchorEl, setThemeAnchorEl] = React.useState<null | HTMLElement>(null);
  const [langAnchorEl, setLangAnchorEl] = React.useState<null | HTMLElement>(null);

  const contactsOpen = Boolean(contactsAnchorEl);
  const themeOpen = Boolean(themeAnchorEl);
  const langOpen = Boolean(langAnchorEl);

  // Обработчики меню контактов
  const handleContactsClick = (event: React.MouseEvent<HTMLElement>) => {
    setContactsAnchorEl(event.currentTarget);
  };
  const handleContactsClose = () => setContactsAnchorEl(null);

  // Обработчики меню темы
  const handleThemeClick = (event: React.MouseEvent<HTMLElement>) => {
    setThemeAnchorEl(event.currentTarget);
  };
  const handleThemeClose = () => setThemeAnchorEl(null);

  // Обработчики меню языка
  const handleLangClick = (event: React.MouseEvent<HTMLElement>) => {
    setLangAnchorEl(event.currentTarget);
  };
  const handleLangClose = () => setLangAnchorEl(null);

  const switchTheme = (theme: ThemeMode) => {
    toggleColorMode(theme);
    handleThemeClose();
  };

  const changeLanguage = (lang: Language) => {
    setLanguage(lang);
    handleLangClose();
  };

  return (
    <AppBar
      position='static'
      sx={{
        boxShadow: 'none',
        backgroundColor: 'transparent',
        backdropFilter: 'blur(12px)',
        backgroundImage: 'none',
        borderBottom: '1px solid #DFE2EB',
      }}
      color='default'
      component='div'
      className={styles.appBar}
    >
      <Box className={styles.headerWrapper}>
        <Toolbar>
          <div className={styles.logoWrapper}>
            {isTablet && (
              <ClientsButtons
                isPrivateClient={isPrivateClient}
                setPrivateClient={setPrivateClient}
              />
            )}
          </div>

          {/* Блок контактов */}
          {isMobile ? (
            <Box>
              <Button
                aria-controls={contactsOpen ? 'contacts-menu' : undefined}
                aria-haspopup='true'
                aria-expanded={contactsOpen ? 'true' : undefined}
                onClick={handleContactsClick}
                sx={{
                  color: '#757575',
                  textTransform: 'none',
                  fontSize: '14px',
                  fontWeight: '400',
                  fontFamily: 'Inter',
                  '&:hover': { backgroundColor: 'transparent' },
                }}
                endIcon={<ChevronDown />}
              >
                Контакты
              </Button>
              <Menu
                id='contacts-menu'
                anchorEl={contactsAnchorEl}
                open={contactsOpen}
                onClose={handleContactsClose}
                MenuListProps={{ 'aria-labelledby': 'contacts-button' }}
              >
                <MenuItem onClick={handleContactsClose}>
                  <Typography
                    component='a'
                    href='tel:+74951773737'
                    sx={{
                      textDecoration: 'none',
                      color: 'inherit',
                      display: 'flex',
                      alignItems: 'center',
                      gap: '8px',
                      width: '100%',
                    }}
                  >
                    <LocalPhoneIcon fontSize='small' /> +7 (495) 177-37-37
                  </Typography>
                </MenuItem>
                <MenuItem onClick={handleContactsClose}>
                  <Typography
                    component='a'
                    href='tel:+78005553535'
                    sx={{
                      textDecoration: 'none',
                      color: 'inherit',
                      display: 'flex',
                      alignItems: 'center',
                      gap: '8px',
                      width: '100%',
                    }}
                  >
                    <LocalPhoneIcon fontSize='small' /> +7 (800) 555-35-35
                  </Typography>
                </MenuItem>
              </Menu>
            </Box>
          ) : (
            <IconButton
              className={styles.buttonLink}
              component='a'
              href='tel:+74951773737'
              aria-label='Позвонить'
              title='Позвонить нам'
            >
              <LocalPhoneIcon color='primary' />
            </IconButton>
          )}

          {/* Блок смены темы */}
          <Box sx={{ display: 'flex', alignItems: 'center', gap: '4px' }}>
            <IconButton
              className={styles.buttonLink}
              onClick={handleThemeClick}
              sx={{
                '&:hover': {
                  backgroundColor: 'transparent',
                },
                '& .MuiTouchRipple-root': {
                  display: 'none',
                },
              }}
              aria-label='Тема оформления'
              aria-controls='theme-menu'
              aria-haspopup='true'
              aria-expanded={themeOpen ? 'true' : undefined}
            >
              {mode === ThemeMode.DARK ? (
                <Sun width={18} height={18} />
              ) : (
                <Sun width={18} height={18} />
              )}
              <ChevronDown width={18} height={18} />
            </IconButton>
            <Menu
              id='theme-menu'
              anchorEl={themeAnchorEl}
              open={themeOpen}
              onClose={handleThemeClose}
            >
              <MenuItem
                onClick={() => switchTheme(ThemeMode.LIGHT)}
                selected={mode === ThemeMode.LIGHT}
              >
                <ListItemIcon>
                  <Brightness7Icon fontSize='small' />
                </ListItemIcon>
                <ListItemText>Светлая тема</ListItemText>
              </MenuItem>
              <MenuItem
                onClick={() => switchTheme(ThemeMode.DARK)}
                selected={mode === ThemeMode.DARK}
              >
                <ListItemIcon>
                  <Brightness4Icon fontSize='small' />
                </ListItemIcon>
                <ListItemText>Тёмная тема</ListItemText>
              </MenuItem>
            </Menu>
          </Box>

          {/* Блок выбора языка */}
          <Box>
            <Button
              className={styles.buttonLink}
              onClick={handleLangClick}
              aria-label='Язык'
              aria-controls='lang-menu'
              aria-haspopup='true'
              aria-expanded={langOpen ? 'true' : undefined}
              endIcon={<ChevronDown width={18} height={18} />}
              sx={{
                color: '#757575',
                textTransform: 'none',
                fontSize: '14px',
                fontWeight: '400',
                fontFamily: 'Inter',
                '&:hover': { backgroundColor: 'transparent' },
              }}
            >
              {language}
            </Button>
            <Menu
              id='lang-menu'
              anchorEl={langAnchorEl}
              open={langOpen}
              onClose={handleLangClose}
              MenuListProps={{ 'aria-labelledby': 'lang-button' }}
            >
              {(Object.values(Language) as Language[]).map((lang) => (
                <MenuItem
                  key={lang}
                  onClick={() => changeLanguage(lang)}
                  selected={language === lang}
                >
                  <ListItemText>{LANGUAGE_NAMES[lang]}</ListItemText>
                </MenuItem>
              ))}
            </Menu>
          </Box>
        </Toolbar>
      </Box>
    </AppBar>
  );
};
