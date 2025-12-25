export const API_URL = 'http://172.17.1.36';

// export const PORT = 8765;

// export const TRAVEL_SERVICE = `${API_URL}:${PORT}/api/v1/travel-service`;
// export const AUTO_SERVICE = `${API_URL}:${PORT}/api/v1/auto-service`;
// export const DMS_SERVICE = `${API_URL}:${PORT}/api/v1/dms-service`;
// export const PROPERTY_SERVICE = `${API_URL}:${PORT}/api/v1/property-service`;

// export const TRAVEL_INSURANCE = `${TRAVEL_SERVICE}/travel-insurance`;
// export const AVIATION_INSURANCE = `${TRAVEL_SERVICE}/aviation-insurance`;
// export const AUTO_INSURANCE = `${AUTO_SERVICE}/auto-insurance`;
// export const DMS_INSURANCE = `${DMS_SERVICE}/insurance`;

// export const FLAT_INSURANCE = `${PROPERTY_SERVICE}/property-insurance`;
// export const PROPERTY_INSURANCE = `${PROPERTY_SERVICE}/property-insurance`;

export const TRAVEL_PORT = 7006;
export const AUTO_PORT = 7007;
export const PROPERTY_PORT = 7005;
export const DMS_PORT = 7004;

export const TRAVEL_SERVICE = `${API_URL}:${TRAVEL_PORT}/api/v1/travel-service`;
export const AUTO_SERVICE = `${API_URL}:${AUTO_PORT}/api/v1/auto-service`;
export const DMS_SERVICE = `${API_URL}:${DMS_PORT}/api/v1/dms-service`;
export const PROPERTY_SERVICE = `${API_URL}:${PROPERTY_PORT}/api/v1/property-service`;

export const TRAVEL_INSURANCE = `${TRAVEL_SERVICE}/travel-insurance`;
export const AVIATION_INSURANCE = `${TRAVEL_SERVICE}/aviation-insurance`;
export const AUTO_INSURANCE = `${AUTO_SERVICE}/auto-insurance`;
export const DMS_INSURANCE = `${DMS_SERVICE}/insurance`;

export const FLAT_INSURANCE = `${PROPERTY_SERVICE}/property-insurance`;
export const PROPERTY_INSURANCE = `${PROPERTY_SERVICE}/indihouse`;
