USE northwind;
UPDATE Products
SET UnitPrice = UnitPrice * 1.15
WHERE ProductName = 'Premium Pizza Sauce'
  AND SupplierID = 30;