import { Drawer, List, ListItem, ListItemText, Toolbar } from '@mui/material';
import styles from './styles.module.css';

export const Sidebar: React.FC = () => {
  return (
    <Drawer variant="permanent" className={styles.sidebar}>
      <Toolbar />
      <List>
        {['Новости', 'Отзывы', 'Управление пользователями', 'О компании'].map((text) => (
          <ListItem key={text}>
            <ListItemText primary={text} />
          </ListItem>
        ))}
      </List>
    </Drawer>
  );
};
