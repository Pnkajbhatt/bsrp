CREATE TABLE customers (
                          id BIGSERIAL PRIMARY KEY,
                          business_id BIGINT NOT NULL REFERENCES businesses(id),
                          name VARCHAR(120) NOT NULL,
                          phone VARCHAR(10)  NOT NULL ,
                          note VARCHAR(300),
                          created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

                          CONSTRAINT uk_business_customer_phone UNIQUE (business_id,phone)
);

CREATE TABLE plans (
                          id BIGSERIAL PRIMARY KEY,
                          business_id BIGINT NOT NULL REFERENCES businesses(id),
                          name VARCHAR(120) NOT NULL,
                          price_paise BIGINT NOT NULL ,
                          DurationInDays INTEGER,
                            is_active BOOLEAN NOT NULL DEFAULT TRUE,
                          created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()

);


CREATE TABLE subscriptions (
                          id BIGSERIAL PRIMARY KEY,
                          business_id BIGINT NOT NULL REFERENCES businesses(id),
                          customer_id BIGINT NOT NULL REFERENCES customers(id),
                          plan_id BIGINT NOT NULL REFERENCES plans(id),
                          start_date DATE  NOT NULL ,
                          end_date DATE NOT NULL ,
                          created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
);

CREATE INDEX idx_subscription_customer ON subscriptions(customer_id);
CREATE INDEX idx_subscription_business ON subscriptions(business_id);