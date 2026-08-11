create table products_current_stock(
digital_product_idno number(3) references digital_products_master,
current_stock number(6))
/
