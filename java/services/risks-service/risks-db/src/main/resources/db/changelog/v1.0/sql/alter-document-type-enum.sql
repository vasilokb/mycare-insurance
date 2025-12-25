CREATE TYPE DocumentTypeNew AS ENUM ('PHOTOGRAPH','INSPECTION_REPORT','CONTRACT', 'COST_ESTIMATE',
    'EXPERT_CONCLUSION','PAYMENT_DOCUMENT','INSURANCE_POLICY');

ALTER TABLE claim_document
    ALTER COLUMN document_type TYPE DocumentTypeNew
        USING (
        CASE document_type::text
            WHEN 'PHOTOGRAPH' THEN 'PHOTOGRAPH'::DocumentTypeNew
            WHEN 'INSPECTION_REPORT' THEN 'INSPECTION_REPORT'::DocumentTypeNew
            WHEN 'OTHER' THEN 'PHOTOGRAPH'::DocumentTypeNew
            ELSE 'PHOTOGRAPH'::DocumentTypeNew
            END
        );

DROP TYPE DocumentType;

ALTER TYPE DocumentTypeNew RENAME TO DocumentType