DROP DATABASE IF EXISTS currencies2;
CREATE DATABASE currencies2;

GRANT SELECT, INSERT, UPDATE, DELETE ON currencies2.* TO 'appuser'@'localhost';
GRANT CREATE, DROP, ALTER ON currencies2.* TO 'appuser'@'localhost';