CREATE TABLE IF NOT EXISTS article (
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    title   VARCHAR(200) NOT NULL,
    content CLOB
    );
-- CLOB = Character Large Object（字符大对象）—— 专门用来存 "非常长的文本" 的数据库类型。