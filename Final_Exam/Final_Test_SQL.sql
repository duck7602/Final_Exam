use final_exam;
DROP TABLE user;
CREATE TABLE IF NOT EXISTS user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(50) NOT NULL,
    email VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    exp_in_year INT,
    pro_skill VARCHAR(50),
    project_id VARCHAR(50) NOT NULL,
    role ENUM('manager', 'employee', 'admin'),
    CHECK ((role = 'manager' AND pro_skill IS NULL)
        OR (role = 'employee' AND exp_in_year IS NULL)
        OR (role = 'admin' AND pro_skill IS NULL
        AND exp_in_year IS NULL))
);

INSERT INTO user (full_name, email, password, exp_in_year, pro_skill, project_id, role) VALUES
('Nguyễn Minh Anh',  'minhanh.manager@finalexam.vn',  '$2y$10$demo_hash_01', 7,  NULL,  'P0001', 'manager'),
('Trần Quốc Bảo',    'quocbao.manager@finalexam.vn',  '$2y$10$demo_hash_02', 10, NULL,  'P0002', 'manager'),
('Lê Thùy Dung',     'thuydung.manager@finalexam.vn', '$2y$10$demo_hash_03', 5,  NULL,  'P0003', 'manager'),

('Phạm Gia Huy',     'giahuy.employee@finalexam.vn',  '$2y$10$demo_hash_04', NULL, 'Java',        'P0001', 'employee'),
('Võ Khánh Linh',    'khanhlinh.employee@finalexam.vn','$2y$10$demo_hash_05',NULL, 'ReactJS',     'P0001', 'employee'),
('Bùi Đức Quân',     'ducquan.employee@finalexam.vn', '$2y$10$demo_hash_06', NULL, 'NodeJS',      'P0002', 'employee'),
('Đặng Hải Nam',     'hainam.employee@finalexam.vn',  '$2y$10$demo_hash_07', NULL, 'MySQL',       'P0003', 'employee'),
('Hoàng Yến Nhi',    'yennhi.employee@finalexam.vn',  '$2y$10$demo_hash_08', NULL, 'UI/UX',       'P0002', 'employee'),

('Admin System',     'admin.system@finalexam.vn',     '$2y$10$demo_hash_09', NULL, NULL,          'P0002',   'admin'),
('Admin Root',       'admin.root@finalexam.vn',       '$2y$10$demo_hash_10', NULL, NULL,          'P0002',   'admin');

SELECT * FROM user;