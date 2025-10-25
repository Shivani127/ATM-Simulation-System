use atmproject; 
create table users(
account_no BIGINT PRIMARY KEY, 
pin varchar(10) not null, name varchar(100) not null, balance decimal (12,2) default 0,
created_at timestamp default current_timestamp);

insert into users (account_no, pin, name, balance) values (1001,'1234','Rima Roy',5000.00);
desc users;
select * from transactions;

create table transactions(
txn_id int auto_increment primary key,
account_no BIGINT, 
txn_type ENUM('DEPOSIT','WITHDRAW','BALANCE_INQUIRY') NOT NULL, amount decimal(12,2) default 0,
txn_time timestamp default current_timestamp, foreign key (account_no) references users(account_no));

insert into transactions(account_no, txn_type, amount) values(1001,'DEPOSIT',1000.00);
select * from transactions;

create table cards(card_no BIGINT PRIMARY KEY,       //optional if u want to use cards, In project this table is not used
account_no BIGINT,
pin varchar(10) not null,
issued_at timestamp default current_timestamp,
foreign key (account_no) references users (account_no));

select * from users;


create table user_details(
account_no BIGINT auto_increment primary key,
username varchar(50), 
account_type ENUM('SAVING','CURRENT','SALARY','BUSINESS') NOT NULL,gender ENUM('MALE','FEMALE','OTHER') NOT NULL,
city varchar(30),state varchar(30),pin_code BIGINT,phone BIGINT NOT NULL,
email varchar(50) NOT NULL,dob date, foreign key (account_no) references users(account_no));

