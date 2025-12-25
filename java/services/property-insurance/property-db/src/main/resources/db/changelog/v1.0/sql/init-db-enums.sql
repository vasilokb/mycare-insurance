CREATE TYPE property_service.HouseType AS ENUM ('WOODEN', 'STONE', 'MIXED');
CREATE TYPE property_service.InsuranceStatus AS ENUM ('PENDING', 'APPROVED','CANCELLED', 'REJECTED');
CREATE TYPE property_service.PaymentFrequency AS ENUM ('ONCE_IN_MONTH', 'ONCE_IN_THREE_MONTHS',
    'ONCE_IN_SIX_MONTHS', 'ONCE_IN_TWELVE_MONTHS');
CREATE TYPE property_service.PaymentStatus AS ENUM ('PAID', 'PENDING', 'FAILED');
CREATE TYPE property_service.PropertyType AS ENUM ('APARTMENT', 'HOUSE');
