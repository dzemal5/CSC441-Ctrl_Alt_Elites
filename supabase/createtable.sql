create table public.destinations (
  id integer generated always as identity primary key,
  name text not null,
  description text not null,
  country text not null,
  image_url text,
  created_at timestamptz not null default now()
);

alter table public.destinations enable row level security;
grant select on public.destinations to anon;
create policy "public read showcase" on public.destinations
for select to anon using(true);