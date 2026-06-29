use StudentDB
create table Students
(
id int primary key identity(1,1),
name varchar(50),
email varchar(100),
phone varchar(20),
);

select * from Students;