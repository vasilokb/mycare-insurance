import { Container, Typography } from '@mui/material';
import { Breads } from './components/Breads';
import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';
import { CompanyCard } from './components/CompanyCard/CompanyCard';
import { Requisites } from './components/Requisites/Requisites';
import { Licenses } from './components/License/License';
import { OtherDocuments } from './components/OtherDocuments/OtherDocuments';
export const AboutCompany: React.FC = () => {
  return (
    <PageWithAnimation>
      <Container>
        <Breads />
        <Typography variant='h4' component='h1' gutterBottom={true} align='center'>
          О компании
        </Typography>
        <CompanyCard />
        <Requisites />
        <Licenses />
        <OtherDocuments />
      </Container>
    </PageWithAnimation>
  );
};
