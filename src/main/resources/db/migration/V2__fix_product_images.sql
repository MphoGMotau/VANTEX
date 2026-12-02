ALTER TABLE product_images
    RENAME COLUMN storage_path TO image_key;

ALTER TABLE product_images
ALTER COLUMN image_key TYPE VARCHAR(1000);

ALTER TABLE product_images
    ADD COLUMN content_type VARCHAR(100) NOT NULL;

ALTER TABLE product_images
    ADD COLUMN is_primary BOOLEAN NOT NULL DEFAULT FALSE;