USE northwind;

SELECT Orders.OrderID,
Orders.ShipName,
Orders.ShipAddress,
Shippers.CompanyName
FROM Orders
JOIN Shippers
ON Orders.ShipVia = Shippers.ShipperID
WHERE Orders.ShipCountry = 'Germany';