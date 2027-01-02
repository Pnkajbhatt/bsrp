CREATE TABLE businesses (
                            id BIGSERIAL PRIMARY KEY,
                            name VARCHAR(120) NOT NULL,
                            email VARCHAR(120) NOT NULL ,
                            phone VARCHAR(20) NOT NULL ,
                            upi_id VARCHAR(20) NOT NULL ,
                            address VARCHAR(120) NOT NULL ,
                            created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()

        CONSTRAINT uk_business_email UNIQUE (email),
        CONSTRAINT uk_business_phone UNIQUE (phone)
);

CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       business_id BIGINT NOT NULL REFERENCES businesses(id),
                       name VARCHAR(120) NOT NULL,
                       email VARCHAR(160) NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       role VARCHAR(20) NOT NULL CHECK (role IN ('OWNER', 'STAFF')),
                       is_active BOOLEAN NOT NULL DEFAULT TRUE,
                       created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
        CONSTRAINT uk_user_email UNIQUE (email),
);

CREATE INDEX idx_users_business_id ON users(business_id);