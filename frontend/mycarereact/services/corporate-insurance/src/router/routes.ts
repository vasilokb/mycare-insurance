const PROJECT_NAME = 'corporate-insurance';

export const insuranceRoutes = {
  risks: {
    promo: `/${PROJECT_NAME}/risks`,
    form: `/${PROJECT_NAME}/risks/application-filling`,
  },
  corporateRisk: {
    constructionInstallationWork: {
      page: `/${PROJECT_NAME}/construction-installation-work`,
      form: `/${PROJECT_NAME}/construction-installation-work/form`,
    },
    insuranceCargo: {
      page: `/${PROJECT_NAME}/insurance-cargo`,
      form: `/${PROJECT_NAME}/insurance-cargo/form`,
    },
  },
  realProperties: {
    buildings: {
      page: `/${PROJECT_NAME}/building`,
      form: `/${PROJECT_NAME}/building/form`,
    },
    commercial: {
      page: `/${PROJECT_NAME}/commercial`,
      form: `/${PROJECT_NAME}/commercial/form`,
    },
  },
};
