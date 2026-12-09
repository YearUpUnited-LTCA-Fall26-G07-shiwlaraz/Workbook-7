USE northwind;

SELECT Products.ProductID,
Products.ProductName,
Products.UnitPrice,
Suppliers.CompanyName
FROM Products
JOIN Suppliers
ON Products.SupplierID = Suppliers.SupplierID
WHERE Products.UnitPrice > 75
ORDER BY Products.ProductName;