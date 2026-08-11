create table cash_sales_master(
cashsales_billno number(6) primary key,
cashsales_date date,
client_idno number(2) references ordinary_clients_master)
/