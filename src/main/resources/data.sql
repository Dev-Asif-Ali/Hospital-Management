-- Patients
INSERT INTO patient (first_name, last_name, gender, blood_group)
VALUES
    ('Sheebu', 'Asif', 'FEMALE', 'A_POSITIVE'),
    ('Sharath', 'Vegya', 'MALE', 'O_POSITIVE'),
    ('Ather', 'Reh', 'MALE', 'B_NEGATIVE'),
    ('Kabir', 'Singh', 'MALE', 'A_NEGATIVE');

-- Doctors
INSERT INTO doctor (name, email, specilization)
VALUES
    ('Dr. Arjun Rao', 'arjun.rao@hospital.com', 'Orthopedics'),
    ('Dr. Meera Nair', 'meera.nair@hospital.com', 'Cardiology'),
    ('Dr. Imran Khan', 'imran.khan@hospital.com', 'Neurology'),
    ('Dr. Pooja Sharma', 'pooja.sharma@hospital.com', 'General Medicine');

--Appointments

INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id)
VALUES
    ('2025-01-15 10:30:00', 'Routine health check-up', 1, 2),
    ('2025-01-16 14:00:00', 'Follow-up for blood test results', 1, 3),
    ('2025-01-18 09:15:00', 'Consultation for chest pain', 2, 4),
    ('2025-01-20 11:00:00', 'Dental consultation', 2, 1);


