# PGR112 Objektorientert programmering (Object Oriented Programming)

Exam in PGR112 at Høyskolen Kristiania, 5 to 6 June 2025.

This repository holds the IntelliJ project and my exam report (2 pages, in Norwegian).

## What the exam was about

A console program in Java that keeps track of vehicles in scrapyards. The program reads scrapyards and vehicles from a text file, stores them in a MySQL database and lets the user query the data from a menu:

1. Import the data and show all vehicles
2. Show the total amount of fuel in all fossil cars
3. Show all vehicles that can be driven
4. Show all vehicles newer than a given year
5. Exit

## How it is built

* `Vehicle` is an abstract class. `FossilCar`, `ElectricCar` and `Motorcycle` extend it.
* `DBservice` talks to MySQL over JDBC with prepared statements.
* `FilLeser` reads `vehicles.txt` and creates the right vehicle type for each entry.

## How to run

1. Run `src/Filer/scrapyard.sql` in MySQL to create the database.
2. Open `EksamenOOPFinal2025/OOPEksamen2025` in IntelliJ IDEA.
3. Write your own MySQL password in `application.properties`.
4. Run `Main`.
