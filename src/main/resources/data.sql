-- Insertar usuario administrador por defecto
-- Username: admin
-- Password: admin123 (encriptada con BCrypt)
-- Email: admin@portfolio.com

INSERT INTO users (username, email, password) 
VALUES ('admin', 'admin@portfolio.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi')
ON DUPLICATE KEY UPDATE username = username;
