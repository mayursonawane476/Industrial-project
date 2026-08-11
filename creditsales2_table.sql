create table credit_sales_details(
creditsales_billno number(6) references credit_sales_master,
digital_product_idno number(3) references digital_products_master,
creditsales_qty number(3),
creditsales_cost number(6))
/