CREATE TABLE spring_of_youth
(
    charid INT NOT NULL,
    stage  INT NOT NULL DEFAULT 0,
    PRIMARY KEY (charid),
    FOREIGN KEY (charid) REFERENCES characters (id) ON DELETE CASCADE
);
