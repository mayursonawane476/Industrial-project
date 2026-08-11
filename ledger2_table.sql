create table retailers_ledger(
retailer_idno number(2) references credit_holder_retailers_master,
outstanding_amount number(6))
/


