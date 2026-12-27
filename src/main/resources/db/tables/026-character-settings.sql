CREATE TABLE character_settings
(
    charid            INT NOT NULL,
    megaphone_setting INT NOT NULL DEFAULT 0,
    PRIMARY KEY (charid),
    FOREIGN KEY (charid) REFERENCES characters (id) ON DELETE CASCADE
);
