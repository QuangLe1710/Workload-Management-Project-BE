-- Alter master_settings table: change value column from varchar to TEXT

ALTER TABLE "master_settings"
    ALTER COLUMN "value" TYPE TEXT;

COMMENT ON COLUMN "master_settings"."value" IS 'Setting value - supports large text content';
