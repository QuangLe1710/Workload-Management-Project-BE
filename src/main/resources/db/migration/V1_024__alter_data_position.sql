UPDATE positions
SET code = CASE
               WHEN code = 'POS_DEV' THEN 'developer'
               WHEN code = 'POS_BRSE' THEN 'brse'
    END
WHERE code IN ('POS_DEV', 'POS_BRSE');