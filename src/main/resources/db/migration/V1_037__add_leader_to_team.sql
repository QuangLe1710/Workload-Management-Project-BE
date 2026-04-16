ALTER TABLE public.teams
    ADD COLUMN leader_id int4 NULL;

-- Unique: 1 user cannot lead more than 1 team
ALTER TABLE public.teams
    ADD CONSTRAINT teams_leader_id_key UNIQUE (leader_id);

-- Foreign key: teams.leader_id → users.id
ALTER TABLE public.teams
    ADD CONSTRAINT teams_leader_id_fkey
        FOREIGN KEY (leader_id) REFERENCES public.users(id);