USE northwind;

DESCRIBE Products;
INSERT INTO Products (ProductName,SupplierID,CategoryID,QuantityPerUnit,UnitPrice,
                      UnitsInStock,UnitsOnOrder,ReorderLevel,Discontinued)
VALUES( 'Premium Pizza Sauce',
        30, 2, '12 bottles per box',
       20.00, 100, 0, 10, 0);