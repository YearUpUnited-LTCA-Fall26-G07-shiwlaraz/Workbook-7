USE northwind;

DESCRIBE Products;
SELECT ProductID, ProductName, UnitPrice
FROM Products
WHERE CategoryID = 8;