create table received_payments(
received_payment_voucherno number(6) primary key,
received_payment_date date,
retailer_idno number(2) references credit_holder_retailers_master,
received_payment_amount number(7),
payment_mode_info varchar(40),
payment_reference_info varchar(40))
/
