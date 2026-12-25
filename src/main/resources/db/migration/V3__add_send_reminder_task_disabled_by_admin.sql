ALTER TABLE send_reminder_task
    ADD COLUMN disabled_by_admin BOOLEAN NOT NULL DEFAULT FALSE;
