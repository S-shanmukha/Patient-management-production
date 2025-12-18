CREATE TABLE IF NOT EXISTS patient
(
    id              UUID PRIMARY KEY,
    name            VARCHAR(255)        NOT NULL,
    email           VARCHAR(255) UNIQUE NOT NULL,
    address         VARCHAR(255)        NOT NULL,
    date_of_birth   DATE                NOT NULL,
    registered_date DATE                NOT NULL
);

INSERT INTO patient (id, name, email, address, date_of_birth, registered_date)
SELECT '123e4567-e89b-12d3-a456-426614174000',
       'John Doe',
       'john.doe@example.com',
       '123 Main St, Springfield',
       '1985-06-15',
       '2024-01-10'
WHERE NOT EXISTS (
    SELECT 1 FROM patient WHERE id = '123e4567-e89b-12d3-a456-426614174000'
);

INSERT INTO patient (id, name, email, address, date_of_birth, registered_date)
SELECT '223e4567-e89b-12d3-a456-426614174001',
       'Jane Smith',
       'jane.smith@example.com',
       '456 Elm St, Springfield',
       '1990-09-25',
       '2024-02-20'
WHERE NOT EXISTS (
    SELECT 1 FROM patient WHERE id = '223e4567-e89b-12d3-a456-426614174001'
);

INSERT INTO patient (id, name, email, address, date_of_birth, registered_date)
SELECT '323e4567-e89b-12d3-a456-426614174002',
       'Alice Johnson',
       'alice.johnson@example.com',
       '789 Oak St, Capital City',
       '1978-12-05',
       '2024-03-15'
WHERE NOT EXISTS (
    SELECT 1 FROM patient WHERE id = '323e4567-e89b-12d3-a456-426614174002'
);

INSERT INTO patient (id, name, email, address, date_of_birth, registered_date)
SELECT '423e4567-e89b-12d3-a456-426614174003',
       'Bob Brown',
       'bob.brown@example.com',
       '321 Pine St, Capital City',
       '1982-03-30',
       '2024-04-05'
WHERE NOT EXISTS (
    SELECT 1 FROM patient WHERE id = '423e4567-e89b-12d3-a456-426614174003'
);

