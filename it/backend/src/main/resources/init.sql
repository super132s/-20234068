-- 创建数据库
CREATE DATABASE IF NOT EXISTS itjobdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE itjobdb;

-- 创建岗位表
CREATE TABLE IF NOT EXISTS job (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '岗位ID',
    company_name VARCHAR(100) NOT NULL COMMENT '企业名称',
    job_name VARCHAR(100) NOT NULL COMMENT '岗位名称',
    salary_range VARCHAR(50) NOT NULL COMMENT '薪资范围',
    location VARCHAR(50) NOT NULL COMMENT '工作地点',
    job_type VARCHAR(50) COMMENT '岗位类型',
    requirements TEXT COMMENT '岗位要求',
    description TEXT COMMENT '岗位描述',
    contact_info VARCHAR(200) COMMENT '联系方式',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='IT岗位信息表';

-- 创建索引
CREATE INDEX idx_company_name ON job(company_name);
CREATE INDEX idx_job_name ON job(job_name);
CREATE INDEX idx_location ON job(location);
CREATE INDEX idx_job_type ON job(job_type);

-- 插入测试数据
INSERT INTO job (company_name, job_name, salary_range, location, job_type, requirements, description, contact_info)
VALUES 
('阿里巴巴', 'Java开发工程师', '25k-40k', '杭州', '后端开发', '1. 本科及以上学历，计算机相关专业\n2. 3年以上Java开发经验\n3. 熟练掌握Spring Boot、Spring Cloud等框架\n4. 熟悉微服务架构设计', '负责核心业务系统的开发和维护，参与技术架构设计和优化。', 'hr@alibaba.com'),
('腾讯', '前端开发工程师', '20k-35k', '深圳', '前端开发', '1. 本科及以上学历，2年以上前端开发经验\n2. 精通Vue、React等主流前端框架\n3. 熟悉前端工程化和性能优化\n4. 有大型项目经验优先', '负责腾讯系产品的前端开发，优化用户体验，提升产品性能。', 'recruit@tencent.com'),
('字节跳动', '全栈开发工程师', '30k-50k', '北京', '全栈开发', '1. 本科及以上学历，3年以上全栈开发经验\n2. 熟练掌握前后端技术栈\n3. 有良好的架构设计能力\n4. 具备快速学习新技术的能力', '负责抖音、今日头条等产品的全栈开发工作。', 'jobs@bytedance.com');