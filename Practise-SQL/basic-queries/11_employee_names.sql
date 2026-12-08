USE northwind;

SELECT FirstName, LastName
FROM Employees;
SELECT CONCAT(FirstName, ' ', LastName) AS FullName
FROM Employees;