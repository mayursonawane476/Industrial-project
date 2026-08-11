create table paid_payments(
paid_payment_voucherno number(6) primary key,
paid_payment_date date,
company_outlet_idno number(2) references company_outlets_master,
paid_payment_amount number(7),
payment_mode_info varchar(40),
payment_reference_info varchar(40))
/
