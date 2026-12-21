ALTER TABLE users
    ADD COLUMN username VARCHAR(255),
    ADD COLUMN phonenumber VARCHAR(20),
    ADD COLUMN status VARCHAR(20) DEFAULT 'ACTIVE' NOT NULL;

ALTER TABLE users
    ALTER COLUMN role SET DEFAULT 'USER';


    /* role: user, moderator, admin
       status: active, inactive, banned

     */


