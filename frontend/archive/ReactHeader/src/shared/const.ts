import { corporateInsuranceRoutes, insuranceRoutes } from 'shared/routes/insurance';

export const navLinksDataForPrivateClient = [
  {
    title: 'Авто',
    path: insuranceRoutes.auto,
  },
  {
    title: 'Имущество',
    options: [
      {
        title: 'Дом',
        path: insuranceRoutes.property.house,
      },
      {
        title: 'Квартира',
        path: insuranceRoutes.property.flat,
      },
    ],
  },
  {
    title: 'Отдых',
    options: [
      {
        title: 'Путешествие',
        path: insuranceRoutes.rest.travel,
      },
    ],
  },
  {
    title: 'Здоровье',
    options: [
      {
        title: 'ДМС',
        path: insuranceRoutes.health.dms,
      },
      {
        title: 'Несчастный случай',
        path: insuranceRoutes.health.dms,
      },
    ],
  },
];

export const navLinksDataForCorporateClient = [
  {
    title: 'Финансы',
    options: [
      {
        title: 'Страхование кредитов',
        path: corporateInsuranceRoutes.finance.credits,
      },
      {
        title: 'Финансовые риски',
        path: corporateInsuranceRoutes.finance.risks,
      },
    ],
  },
  {
    title: 'Здоровье',
    options: [
      {
        title: 'ДМС для бизнеса',
        path: corporateInsuranceRoutes.health.dms,
      },
      {
        title: 'Несчастный случай',
        path: corporateInsuranceRoutes.health.Accident,
      },
    ],
  },
  {
    title: 'Риски',
    options: [
      {
        title: 'Страхование строительно-монтажных работ',
        path: corporateInsuranceRoutes.risks.constructionInstallationWork,
      },
      { title: 'Страхование грузов', path: corporateInsuranceRoutes.risks.insuranceCargo },
    ],
  },
  {
    title: 'Недвижимость',
    options: [
      {
        title: 'Страхование зданий',
        path: corporateInsuranceRoutes.realProperties.building,
      },
      {
        title: 'Страхование коммерческой недвижимости',
        path: corporateInsuranceRoutes.realProperties.commercial,
      },
    ],
  },
];

export type NavLinksData =
  | typeof navLinksDataForPrivateClient
  | typeof navLinksDataForCorporateClient;
