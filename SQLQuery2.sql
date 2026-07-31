CREATE TABLE Products (
    ProductId INT IDENTITY(1,1) PRIMARY KEY,
    ProductName NVARCHAR(100) NOT NULL UNIQUE,
    ProductPrice DECIMAL(10,2) NOT NULL CHECK (ProductPrice >= 0),
    QuantityInHand INT NOT NULL CHECK (QuantityInHand >= 0)
);



select *from Products;
