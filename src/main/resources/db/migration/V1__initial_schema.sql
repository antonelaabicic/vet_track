CREATE TABLE owner (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE species (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE animal (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    date_of_birth DATE,
    weight NUMERIC(6, 2),

    owner_id BIGINT NOT NULL,
    species_id BIGINT NOT NULL,

    CONSTRAINT fk_animal_owner FOREIGN KEY (owner_id) REFERENCES owner(id),
    CONSTRAINT fk_animal_species FOREIGN KEY (species_id) REFERENCES species(id)
);