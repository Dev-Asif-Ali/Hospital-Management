INSERT INTO patient (first_name, last_name, gender, blood_group)
VALUES
    ('Sheebu', 'Asif', 'Female', 'AB-Positive'),
    ('Sharath', 'Vegya', 'Male', 'O-Positive'),
    ('Ather', 'Reh', 'Male', 'AB-Negative'),
    ('Kabir', 'Singh', 'Male', 'A+')
    ON CONFLICT DO NOTHING;
