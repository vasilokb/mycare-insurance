export const API_URL = 'http://172.17.1.36';

export const AUTO_PORT = 7007;
export const PROPERTY_PORT = 7005;

export const PROPERTY_SERVICE = `${API_URL}:${PROPERTY_PORT}/api/v1/property-service`;
export const AUTO_SERVICE = `${API_URL}:${AUTO_PORT}/api/v1/auto-service`;

export const AUTO_PAYMENT_URL = `${AUTO_SERVICE}/claims/submit-autoinsurance`;
