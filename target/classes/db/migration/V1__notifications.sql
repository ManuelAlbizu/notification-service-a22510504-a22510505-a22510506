CREATE TABLE notifications (
    id SERIAL PRIMARY KEY,
    reservation_id VARCHAR NOT NULL,
    event_type VARCHAR NOT NULL,
    recipient VARCHAR NOT NULL,
    status VARCHAR NOT NULL,
    sent_at TIMESTAMP NOT NULL,
    error_message TEXT
);
