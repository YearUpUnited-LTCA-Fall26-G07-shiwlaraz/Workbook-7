USE northwind;

SELECT Products.ProductName,
Categories.CategoryName
FROM Products
JOIN Categories
ON Products.CategoryID = Categories.CategoryID
WHERE Products.UnitPrice = (
SELECT MAX(UnitPrice)
FROM Products
);