create table credit_sales_master(
creditsales_billno number(6) primary key,
creditsales_date date,
retailer_idno number(2) references credit_holder_retailers_master)
/