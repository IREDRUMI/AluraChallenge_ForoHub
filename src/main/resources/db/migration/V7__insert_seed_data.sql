INSERT INTO perfiles (nombre) VALUES ('ROLE_USER');
INSERT INTO perfiles (nombre) VALUES ('ROLE_ADMIN');

INSERT INTO cursos (nombre, categoria, anio, activo) VALUES ('Spring Boot', 'Backend', 2026, 1);
INSERT INTO cursos (nombre, categoria, anio, activo) VALUES ('Java', 'Programacion', 2026, 1);

INSERT INTO usuarios (nombre, email, login, password, activo, fecha_creacion)
VALUES ('Administrador', 'admin@forohub.com', 'admin@forohub.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1, NOW());

INSERT INTO usuarios_perfiles (usuario_id, perfil_id) VALUES (1, 1);
INSERT INTO usuarios_perfiles (usuario_id, perfil_id) VALUES (1, 2);