USE northwind;

SELECT SupplierID, COUNT(*) AS TotalProducts
FROM Products
GROUP BY SupplierID
HAVING COUNT(*) >= 5;