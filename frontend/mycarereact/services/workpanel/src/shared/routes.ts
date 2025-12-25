const initRoute = '/work-panel';
const policies = `${initRoute}/policies`;
const payouts = `${initRoute}/payouts`;
const applications = `${initRoute}/applications`;

export type TTabRoute = 'policies' | 'payouts' | 'applications';

export const routes = {
  policies: {
    index: `${policies}`,
    property: `${policies}/property`,
    auto: `${policies}/auto`,
    dms: `${policies}/dms`,
    travel: `${policies}/travel`,
    risks: `${policies}/risks`,
  },

  payouts: {
    index: `${payouts}`,
    property: `${payouts}/property`,
    auto: `${payouts}/auto`,
    dms: `${payouts}/dms`,
    travel: `${payouts}/travel`,
    risks: `${payouts}/risks`,
    addPayment: `${payouts}/addPayment`,
  },

  applications: {
    index: `${applications}`,
    property: `${applications}/property`,
    auto: `${applications}/auto`,
    dms: `${applications}/dms`,
    travel: `${applications}/travel`,
    risks: `${applications}/risks`,
  },

  home: `${initRoute}/home`,
  profile: `${initRoute}/profile`,
  profileLegal: `${initRoute}/profile/legal`,
  employees: `${initRoute}/employees`,
  clients: `${initRoute}/clients`,
  requests: `${initRoute}/requests`,
  notifications: `${initRoute}/notifications`,
};

export const insuranceRoutes = {
  travel: '/insurance/travel',
  aviation: '/insurance/aviation',
};

export default routes;

