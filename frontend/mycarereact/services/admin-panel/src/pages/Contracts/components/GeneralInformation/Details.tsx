import { List, ListItem, ListItemText, Typography } from '@mui/material';
import { TDetails } from 'pages/Contracts/types/types';
import { FC } from 'react';

export const Details: FC<TDetails> = ({ title, items, marginList, marginTitle, isAviation }) => {
  return (
    <>
      <Typography align='center' variant='h6' sx={{ margin: marginTitle }}>
        {title}
      </Typography>
      <List>
        {items.map(({ name, value }) => {
          return (
            <ListItem key={name} className='listItem' sx={{ margin: marginList }}>
              <ListItemText primary={name} />
              <ListItemText primary={value} />
            </ListItem>
          );
        })}
        {isAviation}
      </List>
    </>
  );
};
