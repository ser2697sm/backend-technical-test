CREATE TABLE users(
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(120) NOT NULL,
    surnames VARCHAR(120) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone_number VARCHAR(12) NOT NULL,

     -- Dirección
    birthdate DATE NOT NULL,
    start_date DATE NOT NULL,
    address_street VARCHAR(255),
    address_city VARCHAR(100),
    address_postal_code VARCHAR(10),

    -- Contacto de emergencia
    emergency_contact_name VARCHAR(150),
    emergency_contact_phone VARCHAR(20),

    role VARCHAR(20) NOT NULL DEFAULT 'STUDENT',
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    constraint uk_users_email UNIQUE (email),

    constraint chk_users_role CHECK (role IN ('STUDENT','MANAGERS','ATTENDEES'))
)