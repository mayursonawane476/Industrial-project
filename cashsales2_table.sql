create table cash_sales_details(
cashsales_billno number(6) references cash_sales_master,
digital_product_idno number(3) references digital_products_master,
cashsales_qty number(3),
cashsales_cost number(6))
/