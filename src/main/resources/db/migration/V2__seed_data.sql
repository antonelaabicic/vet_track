INSERT INTO species (name)
VALUES
    ('Dog'),
    ('Cat'),
    ('Rabbit');

INSERT INTO owner (first_name, last_name, email)
VALUES
    ('Pero', 'Perić', 'pperic@gmail.com'),
    ('Ana', 'Anić', 'aanic@gmail.com');

INSERT INTO animal (name, date_of_birth, weight, owner_id, species_id)
VALUES
    ('Hektor', '2021-05-10', 25.50, 1, 1),
    ('Luna', '2022-08-15', 4.20, 1, 1),
    ('Miki', '2020-03-20', 18.00, 2, 2);