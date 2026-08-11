create table ordinary_clients_master(
client_idno number(3) primary key,
client_name varchar(30) not null,
address varchar(75),
city varchar(15),
gender char(1),
birth_date date,
client_mobileno number(10),
client_emailid varchar(25))
/
