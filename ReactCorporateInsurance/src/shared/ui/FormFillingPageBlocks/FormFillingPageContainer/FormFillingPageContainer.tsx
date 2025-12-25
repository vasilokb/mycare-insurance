import { Box, Typography } from '@mui/material';
import { FC, ReactElement } from 'react';
import { BreadcrumbsElement, Link } from 'shared/ui/Breadcrumbs/BreadcrumbsElement';
import styles from './FormFillingPageContainer.module.scss';

type Props = {
  children: ReactElement | ReactElement[];
  links: Link[];
  title: string;
  subTitle?: string;
};

export const FormFillingPageContainer: FC<Props> = ({ children, links, title, subTitle }) => {
  return (
    <Box
      bgcolor="background.default"
      color="text.primary"
      component="div"
      className={styles.container}
    >
      <BreadcrumbsElement links={links} />
      <Typography color="primary.main" mb={5} component="h3" variant="h4">
        {title}
      </Typography>

      <Typography
        sx={{ textIndent: '40px' }}
        textAlign="center"
        fontStyle="italic"
        maxWidth="500px"
        component="p"
        variant="body1"
      >
        {subTitle}
      </Typography>
      <Box bgcolor="background.paper" color="text.primary" className={styles.wrapper}>
        {children}
      </Box>
    </Box>
  );
};
