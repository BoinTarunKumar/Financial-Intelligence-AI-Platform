-- =====================================================
-- Initial Admin User
-- =====================================================

INSERT INTO users (

first_name,
last_name,
email,
password,
enabled,
account_non_expired,
account_non_locked,
credentials_non_expired,
created_at,
updated_at

)

VALUES (

'Admin',
'User',
'admin@financialai.com',

'$2a$10$wHh6u1N6v6KQhF2T5dN8QeM6WkQ9qjvB5tV6hV5J9uQ6Lw3sY8l5W',

TRUE,
TRUE,
TRUE,
TRUE,

CURRENT_TIMESTAMP,
CURRENT_TIMESTAMP

);

--------------------------------------------------------

INSERT INTO user_roles (

user_id,
role

)

VALUES

(1,'ROLE_ADMIN');

--------------------------------------------------------
-- Sample Document
--------------------------------------------------------

INSERT INTO documents (

file_name,
original_file_name,
content_type,
file_size,
uploaded_path,
extracted_text,
embedding_generated,
processed,
status,
uploaded_by,
uploaded_at

)

VALUES (

'financial-report.pdf',

'financial-report.pdf',

'application/pdf',

102400,

'/uploads/financial-report.pdf',

'Quarterly financial report for AI testing.',

FALSE,

FALSE,

'UPLOADED',

1,

CURRENT_TIMESTAMP

);