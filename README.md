# Millions

## Description

This application is developed as a "mappeoppgave" in the subject IDAT2003 Programmering 2 at NTNU Trondheim.
The application lets the user buy and sell stocks through a simulated stockmarked,
follow the pricechange for the different stocks from week to week, administer their own protfolio and keep track of their transactions,
all with a goal of becomming a millionare!

The project is developed in Java with JavaFX as a GUI-framework.

## Prerequisits
- Java Development Kit (JDK) 25
- Maven 3.9+

## How to run the application

Run the application by writing this `mvn javafx:run` in the terminal
## How to run the tests

Run the tests by writing this `mvn test` in the terminal

## Functionality

### Stocktrade
- Purchase and sale of stocks
- Dynamic stockprices that updates when the player progresses a week
- Calculation of tax and commission when purchaseing og selling a stock

### Portefolio
- Overview of owned stocks
- Net worth of the portefolio
- Playerstatus based on progression in the game

### Statistics
- The current weeksbest and worst performing stocks
- Historical prices
- Highest and lowest price
- Pricechange between weeks
