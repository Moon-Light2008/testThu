CREATE DATABASE TravelWishlistDB;
GO
USE TravelWishlistDB;
GO

CREATE TABLE Destinations (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(100) NOT NULL,
    country NVARCHAR(100) NOT NULL,
    budget_est INT NOT NULL CHECK (budget_est >= 0),
    is_visited BIT NOT NULL
);
GO

INSERT INTO Destinations (name, country, budget_est, is_visited) VALUES
(N'Hội An', N'Việt Nam', 3000000, 1),
(N'Hà Giang', N'Việt Nam', 5000000, 0),
(N'Singapore', N'Singapore', 15000000, 0),
(N'Paris', N'Pháp', 50000000, 0),
(N'Đà Lạt', N'Việt Nam', 4000000, 1);
GO