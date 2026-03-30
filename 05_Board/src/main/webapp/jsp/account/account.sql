create table login_test(
    l_id varchar2(30 char) primary key,
    l_pw varchar2(30 char) not null,
    l_name varchar2(30 char) not null
);

insert into login_test values ('es1004', 'es1004', 'eses');
insert into login_test values ('aa', 'aa', 'AAAA');
insert into login_test values ('bb', 'bb', 'BBBB');

select *
from login_test;