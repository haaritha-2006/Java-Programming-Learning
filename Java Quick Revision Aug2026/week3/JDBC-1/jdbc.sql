create database jdbcforyoutube;
use jdbcforyoutube;
show tables;
create table student1(
rno int primary key,
stdname varchar(20),
location varchar(20));

describe student1;
select*from student1;

describe course;
select*from course;

insert into student1 values(1,'aarav','bangalore'),(2,'sameera','chennai'),(3,'Ravi','tanjore');