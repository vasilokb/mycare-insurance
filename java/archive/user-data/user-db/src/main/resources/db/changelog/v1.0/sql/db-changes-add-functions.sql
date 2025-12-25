ALTER TABLE authority ALTER COLUMN authority_id SET DEFAULT gen_random_uuid();
ALTER TABLE address ALTER COLUMN address_id SET DEFAULT gen_random_uuid();
ALTER TABLE phone ALTER COLUMN phone_id SET DEFAULT gen_random_uuid();
