ALTER TABLE users
    RENAME COLUMN phonenumber TO phone_number;

ALTER TABLE authors
    ALTER COLUMN biography TYPE VARCHAR(1000);
