ALTER TABLE reservations
    ADD COLUMN created_by_user_id UUID NOT NULL,
    ADD CONSTRAINT fk_reservations_created_by_user_id
        FOREIGN KEY (created_by_user_id)
        REFERENCES users (id);