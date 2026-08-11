create table inwarded_products_master(
inward_billno number(6) primary key,
inward_date date,
company_outlet_idno number(2) references company_outlets_master)
/
