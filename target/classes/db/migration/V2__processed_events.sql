CREATE TABLE processed_events (
    event_id VARCHAR NOT NULL,
    event_type VARCHAR NOT NULL,
    processed_at TIMESTAMP NOT NULL,
    PRIMARY KEY (event_id, event_type)
);
