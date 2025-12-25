import { FC } from 'react';
import { DmsPersonInfoCard } from './DmsPersonInfoCard';

const personData = {
  fullName: 'Иванов Иван Иванович',
  birthDate: '01.01.1990',
  gender: 'Мужской',
  passport: 'МС 3123214',
};

const DmsInsuranceObject: FC = () => {
  return (
    <>
      <DmsPersonInfoCard title='Застрахованный' {...personData} />
      <br />
      <DmsPersonInfoCard title='Страхователь' {...personData} />
    </>
  );
};

export default DmsInsuranceObject;
