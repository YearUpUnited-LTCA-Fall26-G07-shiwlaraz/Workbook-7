USE northwind;

SELECT Orders.OrderID,
Orders.OrderDate,
Orders.ShipName,
Orders.ShipAddress
FROM Orders
JOIN `Order Details`
ON Orders.OrderID = `Order Details`.OrderID
JOIN Products
ON `Order Details`.ProductID = Products.ProductID
WHERE Products.ProductName = 'Sasquatch Ale';