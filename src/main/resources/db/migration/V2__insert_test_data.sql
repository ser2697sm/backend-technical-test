INSERT INTO courses (name, price) VALUES
    ('FRONTEND',  1200.00),
    ('BACKEND',   1200.00),
    ('FULLSTACK', 2000.00);

INSERT INTO students (
    name, surnames, email, phone_number, birthdate, start_date,
    address_street, address_city, address_postal_code,
    emergency_contact_name, emergency_contact_phone,
    course_id, notes, active
)
VALUES
    ('Ana', 'Ruiz López', 'ana.ruiz@example.com', '600111222', '1998-04-12',
     CURRENT_DATE - 10,
     'Calle Mayor 1', 'Lorca', '30800',
     'Luis Ruiz', '600999111',
     (SELECT course_id FROM courses WHERE name = 'BACKEND'),
     'It is recommended for a former student', TRUE),

    ('Carlos', 'Gómez Pérez', 'carlos.gomez@example.com', '611222333', '1995-09-30',
     (CURRENT_DATE - INTERVAL '2 months')::date,
     'Avenida Juan Carlos I 25', 'Murcia', '30008',
     'María Pérez', '611999222',
     (SELECT course_id FROM courses WHERE name = 'BACKEND'),
     NULL, TRUE),

    ('Lucía', 'Martín Sánchez', 'lucia.martin@example.com', '622333444', '2000-01-20',
     (CURRENT_DATE - INTERVAL '6 months')::date,
     'Calle Alfonso X 8', 'Cartagena', '30201',
     'Pedro Martín', '622999333',
     (SELECT course_id FROM courses WHERE name = 'FULLSTACK'),
     'Request an invoice for every payment', TRUE),

    ('Javier', 'Navarro Gil', 'javier.navarro@example.com', '633444555', '1992-07-05',
     (CURRENT_DATE - INTERVAL '14 months')::date,
     'Plaza de España 3', 'Alicante', '03001',
     'Elena Gil', '633999444',
     (SELECT course_id FROM courses WHERE name = 'FULLSTACK'),
     'Temporary leave', FALSE),

    ('Marta', 'Sáez Romero', 'marta.saez@example.com', '644555666', '1999-11-15',
     CURRENT_DATE - 3,
     'Calle Colón 12', 'Valencia', '46004',
     'Andrés Sáez', '644999555',
     (SELECT course_id FROM courses WHERE name = 'FRONTEND'),
     NULL, TRUE);

INSERT INTO payments (student_id, amount, status_payment,payment_date, concept)
VALUES
    ((SELECT student_id FROM students WHERE email = 'ana.ruiz@example.com'),
     1200.00, 'PAID',CURRENT_DATE - 5, 'Full payment for the course'),

    ((SELECT student_id FROM students WHERE email = 'carlos.gomez@example.com'),
     400.00,'PARTIALLY_PAID', CURRENT_DATE - 55, 'Tuition'),

    ((SELECT student_id FROM students WHERE email = 'lucia.martin@example.com'),
     500.00,'PARTIALLY_PAID', CURRENT_DATE - 170, 'Tuition'),
    ((SELECT student_id FROM students WHERE email = 'lucia.martin@example.com'),
     500.00, 'PARTIALLY_PAID', CURRENT_DATE - 140, 'Second installment'),
    ((SELECT student_id FROM students WHERE email = 'lucia.martin@example.com'),
     500.00, 'PARTIALLY_PAID', CURRENT_DATE - 110, 'Third installment');

CREATE EXTENSION IF NOT EXISTS pgcrypto;

INSERT INTO academy_staff (name, surnames, email, password, role) VALUES
    ('Laura',  'García Pérez',  'manager@academy.com',   crypt('manager123',   gen_salt('bf', 10)), 'MANAGER'),
    ('Daniel', 'López Ruiz',    'assistant@academy.com', crypt('assistant123', gen_salt('bf', 10)), 'ASSISTANT');