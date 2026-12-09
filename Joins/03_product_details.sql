USE northwind;

SELECT Products.ProductID,
Products.ProductName,
Products.UnitPrice,
Categories.CategoryName,
Suppliers.CompanyName
FROM Products
JOIN Categories
ON Products.CategoryID = Categories.CategoryID
JOIN Suppliers
ON Products.SupplierID = Suppliers.SupplierID
ORDER BY Products.ProductName;