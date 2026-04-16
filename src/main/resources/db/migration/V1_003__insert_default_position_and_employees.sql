
INSERT INTO public.positions (code, "name")
VALUES ('POS_DEV', 'Developer');

INSERT INTO public.employees (id, full_name, position_id, created_at, updated_at)
VALUES
    (1, 'Nguyễn Văn An',  (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW()),
    (2, 'Trần Thị Bích',  (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW()),
    (3, 'Lê Hoàng Nam',   (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW()),
    (4, 'Phạm Minh Tuấn', (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW()),
    (5, 'Hoàng Thu Thủy', (SELECT id FROM public.positions WHERE code = 'POS_DEV'), NOW(), NOW());

INSERT INTO public.users (username, "password", is_active, role_id, created_at, updated_at)
VALUES (
           'brse_leader', -- Username
           '$2a$10$R62vH8mrfljjIam3YkAvjOEH2Z15UxTWdFQZNSOma0ZYMeQ63w.72', --123456
           true,
           (SELECT id FROM public.roles WHERE code = 'ROLE_BRSE_PL'),
           NOW(),
           NOW()
       );