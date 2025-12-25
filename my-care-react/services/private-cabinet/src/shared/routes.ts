const initRoute = '/private-cabinet';

const policies = `${initRoute}/policies`;
const payments = `${initRoute}/payments`;

export type TTabRoute = 'policies' | 'payments';

export const routes = {
  privateCabinet: initRoute,

  policies: {
    index: `${policies}`,
    property: `${policies}/property`,
    auto: `${policies}/auto`,
    dms: `${policies}/dms`,
    travel: `${policies}/travel`,
    risks: `${policies}/risks`,
  },
  payments: {
    index: `${payments}`,
    property: `${payments}/property`,
    auto: `${payments}/auto`,
    dms: `${payments}/dms`,
    travel: `${payments}/travel`,
    risks: `${payments}/risks`,

    addPayment: `${payments}/addPayment`,
  },

  notifications: `${initRoute}/notifications`,
  profile: `${initRoute}/profile`,
  profileLegal: `${initRoute}/profile/legal`,
};

export const insuranceRoutes = {
  travel: '/insurance/travel',
  aviation: '/insurance/aviation',
};
