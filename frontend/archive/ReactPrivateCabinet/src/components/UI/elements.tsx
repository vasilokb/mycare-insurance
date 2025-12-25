import { Box, type BoxProps, type LinkProps, Link as StyledLink } from '@mui/material';
import { forwardRef } from 'react';
import { Link } from 'react-router-dom';

// * use Branching for precise styling of different @components
export const Wrapper = forwardRef<HTMLElement, BoxProps>(function Wrapper(
  { component, children, ...restProps },
  ref
) {
  const styleProps = {
    sx: {},
    boxShadow: 0,
  };
  switch (component) {
    case 'section': {
      styleProps.sx = {
        bgcolor: 'background.paper',
        color: 'text.primary',
        borderRadius: '10px',
        padding: '10px',
      };
      styleProps.boxShadow = 2;
      break;
    }
    case 'dialog': {
      styleProps.sx = {
        bgcolor: 'background.paper',
        color: 'text.primary',
      };
      break;
    }
    case 'article': {
      styleProps.sx = {
        bgcolor: 'background.paper',
        color: 'text.primary',
        borderRadius: '10px',
      };
      styleProps.boxShadow = 2;
      break;
    }
    case 'aside': {
      styleProps.sx = {
        bgcolor: 'background.paper',
        color: 'text.primary',
        padding: '10px',
      };
      styleProps.boxShadow = 2;
      break;
    }
    case 'header': {
      styleProps.sx = {
        bgcolor: 'background.main',
        color: 'text.contrast',
      };
      break;
    }
    default: {
      styleProps.sx = {
        bgcolor: 'inherit',
        color: 'inherit',
      };
    }
  }
  return (
    <Box ref={ref} component={component} {...restProps} {...styleProps}>
      {children}
    </Box>
  );
});

interface AnchorProps extends LinkProps {
  to: string;
}

export const Anchor = forwardRef<HTMLElement, AnchorProps>(function Anchor({
  children,
  to,
  ref,
  ...rest
}: AnchorProps) {
  return (
    <Link to={to}>
      <StyledLink
        ref={ref}
        sx={{
          color: 'text.info',
          textDecoration: 'none',
          // fontFamily: 'Open Sans, sans-serif',
          '&:hover': {
            textDecoration: 'underline',
          },
        }}
        {...rest}
      >
        {children}
      </StyledLink>
    </Link>
  );
});
