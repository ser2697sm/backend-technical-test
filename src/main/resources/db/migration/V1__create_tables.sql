CREATE TABLE courses (
    course_id UUID PRIMARY KEY DEFAULT uuidv7(),
    name       VARCHAR(20) NOT NULL,
    price     NUMERIC(10,2) NOT NULL,

    CONSTRAINT chk_courses_name CHECK (name IN ('BACKEND', 'FRONTEND', 'FULLSTACK')),
    CONSTRAINT chk_courses_price CHECK (price > 0)
);

CREATE TABLE users (
    user_id UUID PRIMARY KEY DEFAULT uuidv7(),
    name VARCHAR(120) NOT NULL,
    surnames VARCHAR(120) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone_number VARCHAR(12) NOT NULL,

    birthdate DATE NOT NULL,
    start_date DATE NOT NULL,

    -- Address
    address_street VARCHAR(255) NOT NULL,
    address_city VARCHAR(100) NOT NULL,
    address_postal_code VARCHAR(10) NOT NULL,

    -- Emergency contact
    emergency_contact_name VARCHAR(150) NOT NULL,
    emergency_contact_phone VARCHAR(20) NOT NULL,

    -- Course in which one is enrolled
    course_id UUID NOT NULL,

    notes VARCHAR(50),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_users_email UNIQUE (email),
    CONSTRAINT fk_users_courses
        FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

CREATE INDEX idx_users_course_id ON users(course_id);

CREATE TABLE payments (
    payment_id   UUID PRIMARY KEY DEFAULT uuidv7(),
    user_id      UUID        NOT NULL,
    amount       NUMERIC(10,2) NOT NULL,
    payment_date DATE          NOT NULL,
    concept      VARCHAR(255)  NOT NULL,
    created_at   TIMESTAMPTZ   NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_payments_amount CHECK (amount > 0),
    CONSTRAINT fk_payments_users
        FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE INDEX idx_payments_user_id ON payments(user_id);