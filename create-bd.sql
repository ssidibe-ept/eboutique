CREATE DATABASE e_boutique;

CREATE USER 'e_boutique'@'localhost' IDENTIFIED BY 'e_boutique';

GRANT ALL PRIVILEGES ON eboutique.* TO 'e_boutique'@'localhost';

FLUSH PRIVILEGES;
