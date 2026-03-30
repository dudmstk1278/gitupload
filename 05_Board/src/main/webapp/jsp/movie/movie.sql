create table movie_test(
    m_no number(3) primary key,
    m_title varchar2(30 char) not null,
    m_actor varchar2(30 char) not null,
    m_img varchar2(200 char) not null,
    m_story varchar2(500 char) not null
);

create sequence movie_test_seq;

insert into movie_test values (movie_test_seq.nextval, '왕과 사는 남자', '박지훈', 'a.jpg', '단종과 엄흥도 이야기');

INSERT INTO movie_test VALUES (movie_test_seq.nextval, '파묘', '최민식', 'pamyo.jpg', '거액의 돈을 받고 수상한 묘를 이장한 풍수사와 장의사에게 벌어지는 기이한 사건');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '범죄도시4', '마동석', 'crime_city4.jpg', '괴물형사 마석도가 온라인 불법 도박 조직을 소탕하기 위해 나서는 액션');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '기생충', '송강호', 'parasite.jpg', '전원이 백수인 기택네 장남이 고액 과외 면접을 보러 가면서 시작되는 두 가족의 만남');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '헤어질 결심', '박해일', 'decision.jpg', '산에서 벌어진 변사 사건을 수사하던 형사가 사망자의 아내를 만나며 느끼는 복잡한 감정');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '명량', '최민식', 'myeongryang.jpg', '단 12척의 배로 330척에 달하는 왜군의 배를 물리친 이순신 장군의 명량해전');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '신과함께', '하정우', 'along_god.jpg', '화재 사고 현장에서 죽음을 맞이한 소방관이 저승에서 49일 동안 재판을 받는 과정');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '부산행', '공유', 'busan_train.jpg', '정체불명의 바이러스가 전국으로 확산되는 가운데 부산행 KTX에 몸을 실은 사람들의 사투');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '택시운전사', '송강호', 'taxi_driver.jpg', '1980년 5월, 광주의 실상을 전 세계에 알리기 위해 길을 떠난 택시운전사와 독일 기자');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '광해', '이병헌', 'gwanghae.jpg', '조선 광해군 8년, 독살 위협에 놓인 왕을 대신하여 가짜 왕 노릇을 하게 된 천민 하선');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '올드보이', '최민식', 'oldboy.jpg', '이유도 모른 채 15년 동안 감금되었던 남자가 자신을 가둔 범인을 찾아나서는 복수극');

select * from movie_test;
