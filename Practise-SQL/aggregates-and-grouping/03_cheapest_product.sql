USE northwind;
SELECT ProductName, UnitPrice
FROM Products
WHERE UnitPrice = (
    SELECT MIN(UnitPrice)
    FROM Products)
;