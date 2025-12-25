import { getCurrentProgram, getSum } from 'entities/financialRisks/components/InfoBlock/utils';
import { DMS_TYPE, PAYMENT_FREQUENCY } from 'entities/financialRisks/const';
import { DmsForm } from 'entities/financialRisks/types/formTypes';

export type AdaptedToBackendData = {
  startDate: Date;
  endDate: Date;
  cost: number;
  paymentFrequency: string;
  paymentSum: number;
  dmsProgram: {
    dmsType: string;
    clinicService: boolean;
    hospitalization: boolean;
    stomatology: boolean;
    ambulance: boolean;
    callingDoctor: boolean;
  };
};

export const adaptDataToBackend = (data: DmsForm) => {
  const {
    dentalCare,
    emergencyHospitalization,
    emergencyMedicalCare,
    insuranceStartDate,
    insuranceEndDate,
    insuranceCity,
    paymentFrequency,
    dateOfBirthOfInsured,
    callingDoctorAtHome,
    polyclinicServices,
  } = data;

  const currentProgram = getCurrentProgram(
    dentalCare,
    emergencyHospitalization,
    emergencyMedicalCare
  );

  const dmsType = DMS_TYPE[currentProgram];

  const fullAge = new Date().getFullYear() - dateOfBirthOfInsured.getFullYear();

  const res: AdaptedToBackendData = {
    startDate: insuranceStartDate,
    endDate: insuranceEndDate,
    cost: Number(getSum(currentProgram, insuranceCity, fullAge, Number(paymentFrequency))),
    paymentFrequency:
      PAYMENT_FREQUENCY[paymentFrequency as unknown as keyof typeof PAYMENT_FREQUENCY],
    paymentSum: Number(getSum(currentProgram, insuranceCity, fullAge, Number(paymentFrequency))),
    dmsProgram: {
      dmsType,
      clinicService: polyclinicServices,
      hospitalization: emergencyHospitalization,
      stomatology: dentalCare,
      ambulance: emergencyMedicalCare,
      callingDoctor: callingDoctorAtHome,
    },
  };

  return res;
};
