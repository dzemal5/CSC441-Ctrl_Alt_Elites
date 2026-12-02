create table public.destinations (
  id integer generated always as identity primary key,
  name text not null,
  description text not null,
  country text not null,
  image_url text,
  created_at timestamptz not null default now()
);
