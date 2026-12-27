CREATE TABLE buyback_items
(
    id          BIGINT   NOT NULL AUTO_INCREMENT,
    charid      INT      NOT NULL,
    itemid      INT      NOT NULL,
    quantity    INT      NOT NULL,
    owner       VARCHAR(45) NOT NULL DEFAULT '',
    flag        INT      NOT NULL DEFAULT 0,
    expiration  BIGINT   NOT NULL DEFAULT -1,
    giftfrom    VARCHAR(45) NOT NULL DEFAULT '',
    equip_stats VARCHAR(512) DEFAULT NULL,
    sold_time   BIGINT   NOT NULL,
    PRIMARY KEY (id),
    KEY charid (charid),
    FOREIGN KEY (charid) REFERENCES characters (id) ON DELETE CASCADE
);
