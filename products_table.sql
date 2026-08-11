create table digital_products_master(
digital_product_idno number(3) primary key,
product_name varchar(30) not null,
brand_name varchar(25),
model_no_name varchar(30),
standard_cost number(6),
GST_in_per number(5,2),
technical_config varchar(30),
product_size varchar(25),
additional_info varchar(30))
/

