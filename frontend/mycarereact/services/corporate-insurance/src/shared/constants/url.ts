export const API_URL = 'http://172.17.1.36';

export const RISK_PORT = 7008;
export const PROPERTY_PORT = 7005;

export const PROPERTY_SERVICE = `${API_URL}:${PROPERTY_PORT}/api/v1/property-service`;
export const RISK_SERVICE = `${API_URL}:${RISK_PORT}/api/v1/risks-service`;

export const COMMERCIAL_SERVICE_URL = `${PROPERTY_SERVICE}/propertyinsurance`;
export const CIW_SERVICE_URL = `${RISK_SERVICE}/insurance/constructioninstallation`;
export const CARGO_SERVICE_URL = `${RISK_SERVICE}/insurance/cargo`;
