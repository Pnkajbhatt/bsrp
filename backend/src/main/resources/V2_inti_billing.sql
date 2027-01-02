CREATE TABLE invoices (
                            id BIGSERIAL PRIMARY KEY,
                            business_id BIGINT NOT NULL REFERENCES businesses(id),
                            payment_id BIGINT NOT NULL REFERENCES payments(id),
                            invoice_number VARCHAR(120)  NOT NULL ,
                            amount_paise BIGINT NOT NULL ,
                            receipt_token VARCHAR(120)  NOT NULL ,
                            created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

            CONSTRAINT uk_invoice_payment UNIQUE (payment_id),
            CONSTRAINT uk_receipt_token UNIQUE (uk_receipt_token),
);

CREATE TABLE payments (
                       id BIGSERIAL PRIMARY KEY,
                       business_id BIGINT NOT NULL REFERENCES businesses(id),
                       subscription_id BIGINT NOT NULL REFERENCES subscriptions(id),
                       amount_paise BIGINT NOT NULL ,
                       payment_mode VARCHAR(20) NOT NULL CHECK (payment_mode IN ('CASH','UPI')),
                       utr_number VARCHAR(120) NOT NULL ,
                       request_key VARCHAR(120) NOT NULL,
                       confirmed_by BIGINT NOT NULL  REFERENCES users(id),
                        paid_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

            CONSTRAINT uk_business_request_key UNIQUE (business_id,request_key),
            CONSTRAINT uk_utr_number UNIQUE (utr_number),
);

CREATE INDEX idx_invoice_number ON invoices(invoice_number);
CREATE INDEX idx_receipt_token ON invoices(receipt_token);

CREATE INDEX idx_payment_subscription ON payments(subscription_id);
CREATE INDEX idx_payment_business ON payments(business_id);