
use automobile_db;
create table users(
username varchar(50),
password varchar(50)

);
insert into users (username,password) values ("kartzz","Ilan");
select * from automobile_db.users;
ALTER TABLE users ADD COLUMN role VARCHAR(50);

