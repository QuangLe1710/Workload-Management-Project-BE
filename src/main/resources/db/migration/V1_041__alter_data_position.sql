-- 1. Update dữ liệu cũ
UPDATE positions
SET
    name = 'FE',
    code = 'fe',
    updated_at = NOW()
WHERE code = 'developer';

UPDATE positions
SET
    name = 'BE',
    code = 'be',
    updated_at = NOW()
WHERE code = 'brse';


-- 2. Insert các position mới (trừ FE, BE)
INSERT INTO positions (name, code, created_at, updated_at)
SELECT
    name,
    LOWER(name),
    NOW(),
    NOW()
FROM (
         VALUES
             ('Br.SE'),
             ('FS'),
             ('Cloud'),
             ('SAP'),
             ('Network'),
             ('Mobile'),
             ('DevOps'),
             ('PM'),
             ('UI/UX'),
             ('Blockchain'),
             ('CDS'),
             ('QA'),
             ('3D Simulation'),
             ('Data Engineer'),
             ('DBA'),
             ('Publishing, CSS')
     ) AS t(name)
WHERE NOT EXISTS (
    SELECT 1 FROM positions p WHERE LOWER(p.code) = LOWER(t.name)
);