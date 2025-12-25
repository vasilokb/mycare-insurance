import { FC, memo, ReactNode } from 'react';
import { Link } from 'react-router-dom';
import { Link as StyledLink } from '@mui/material';

interface IProps {
  children: ReactNode;
  className?: string;
  to: string;
}

const Anchor: FC<IProps> = ({ children, to }) => (
  <Link to={to}>
    <StyledLink
      sx={{
        color: 'text.info',
        // textDecoration: 'none',
        fontFamily: 'Open Sans, sans-serif',
        '&:hover': {
          textDecoration: 'underline',
        },
      }}
    >
      {children}
    </StyledLink>
  </Link>
);

export default memo(Anchor);
