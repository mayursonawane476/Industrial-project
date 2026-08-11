create table inwarded_products_details(
inward_billno number(6) references inwarded_products_master,
digital_product_idno number(3) references digital_products_master,
inward_qty number(3),
inward_cost number(6))
/
