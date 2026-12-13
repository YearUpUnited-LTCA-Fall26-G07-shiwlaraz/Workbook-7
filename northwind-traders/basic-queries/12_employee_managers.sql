USE northwind;

SELECT FirstName, LastName, Title
FROM Employees
WHERE Title LIKE '%manager%'