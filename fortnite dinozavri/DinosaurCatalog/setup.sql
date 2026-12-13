CREATE DATABASE DinosaurCatalog;
GO

USE DinosaurCatalog;
GO

CREATE TABLE Dinosaurs (
    ID INT IDENTITY(1,1) PRIMARY KEY,
    Name NVARCHAR(100) NOT NULL,
    Period NVARCHAR(50) NOT NULL,
    Diet NVARCHAR(50) NOT NULL
);
GO

INSERT INTO Dinosaurs (Name, Period, Diet)
VALUES
('Tyrannosaurus', 'Cretaceous', 'Carnivore'),
('Stegosaurus', 'Jurassic', 'Herbivore'),
('Triceratops', 'Cretaceous', 'Herbivore');
GO
