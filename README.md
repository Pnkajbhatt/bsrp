# BSRP: Bills and Subscription Resource Planning

A multi-tenant subscription and billing web app for local businesses such as gyms. It tracks whose plan is ending, records prepaid payments, creates receipts and opens a ready-made WhatsApp message.

**Status:** V1 in development (planned 1–14 January 2027). The features below describe the V1 target.

## Problem

Many small businesses track members in notebooks or spreadsheets. Renewals get missed, payment records do not match, and sending receipts takes manual work.

## V1 features

- **Accounts:** business signup, JWT login, Owner and Staff roles
- **Customers:** add, edit and search
- **Plans and subscriptions:** create plans, assign, renew, Active/Inactive by expiry date
- **Payments:** staff check the money, then confirm it as cash or online
- **Receipts:** PDF created on demand at an unguessable link, `/r/{token}`
- **WhatsApp:** click-to-chat button with the message filled in; staff press send
- **Today screen:** expiring customers and yesterday's collection
- **Export:** payments to Excel

## Business rules

1. Prepaid only. An invoice is created only when the full amount is received.
2. Confirming the same request twice records one payment and one renewal.
3. An early renewal adds to the current expiry. A late one starts on the payment date.
4. A lapsed customer becomes Inactive and is not deleted for lapsing.
5. The WhatsApp button is disabled more than 3 days after expiry.
6. Each business sees only its own data.
7. Staff cannot delete records or export revenue.

## Payment flow

```mermaid
flowchart TD
    A[Staff send renewal reminder] --> B[Customer pays by cash or UPI]
    B --> C[Staff check the money]
    C --> D[Confirm Payment]
    D --> E[Invoice saved and subscription renewed]
    E --> F[Receipt link created]
    F --> G[Staff send it on WhatsApp]
```

## Tech stack

| Layer | Choice |
| --- | --- |
| Backend | Java 21, Spring Boot, Spring Security, Spring Data JPA |
| Frontend | React (Vite), Tailwind CSS |
| Database | PostgreSQL, Flyway migrations |
| Documents | OpenPDF for receipts, Apache POI for Excel |
| Local setup | Docker Compose for PostgreSQL |
| Hosting | Azure App Service, Azure Database for PostgreSQL |
| CI/CD | GitHub Actions |

## Architecture

A modular monolith: one Spring Boot app serves the API and the built React files.

| Module | Responsibility |
| --- | --- |
| `identity` | Businesses, users, login, roles |
| `membership` | Customers, plans, subscriptions |
| `billing` | Payments, invoices, receipts, export |
| `notification` | WhatsApp message text and links |

## Data model

| Table | Main columns |
| --- | --- |
| `businesses` | id, name, phone |
| `users` | id, business_id, email, password_hash, role |
| `customers` | id, business_id, name, phone |
| `plans` | id, business_id, name, price_paise, duration_days |
| `subscriptions` | id, business_id, customer_id, plan_id, start_date, end_date |
| `payments` | id, business_id, subscription_id, amount_paise, mode, request_key, paid_at |
| `invoices` | id, business_id, payment_id, number, receipt_token |

Money is stored in paise as integers. `request_key` is unique per business, which blocks double payments. Active/Inactive is worked out from `end_date`.

## Repository layout

```text
bsrp/
├── backend/     Spring Boot app
├── frontend/    React app
├── docs/        diagrams and screenshots
└── README.md
```

## Roadmap to V1

| Days | Work |
| --- | --- |
| 1 | GitHub repository and folders |
| 2–3 | Project setup, database, login and roles |
| 4–6 | Customers, plans, renewals |
| 7–9 | Payment confirmation and receipt PDF |
| 10–11 | WhatsApp button, Today screen, Excel export |
| 12 | Azure database and App Service |
| 13 | Automatic deploy with GitHub Actions |
| 14 | Manual testing, README, demo video |

## Testing

V1 is tested by hand with made-up data, plus one automated test showing that business B cannot read business A's data.

- Confirm the same payment twice
- Log in as Staff and try restricted actions
- Check renewals before and after expiry
- Open a receipt link on a phone
- Match the Excel total with the payments entered

## Not in V1

Excel import, pause and freeze, void and reverse, editable message text, audit log, GST invoices, payment gateway, WhatsApp Cloud API, partial payments, promotions.