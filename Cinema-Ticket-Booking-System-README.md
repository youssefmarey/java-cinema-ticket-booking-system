# Cinema Ticket Booking System

A console-based Java application that simulates a simple cinema seat booking system.

## Project Overview

The cinema contains **5 rows** with **6 seats per row**. Each seat is represented by a character:

- `O` — Available seat
- `X` — Booked seat

The application provides a menu for displaying seats, booking and cancelling reservations, listing movies, and showing seat statistics.

## Features

- Display the seat layout.
- Book a seat using its seat number.
- Cancel an existing booking.
- Display the list of movies.
- Show the number of available and booked seats.
- Validate seat numbers and prevent invalid booking or cancellation actions.
- Display a goodbye message when exiting.

## Seat Number Format

The seat number combines the row number and column number.

For example, `12` means **row 1, seat 2**.

Valid seat numbers range from `11` to `56`, using row numbers from `1` to `5` and seat numbers from `1` to `6`.

## Movies

- Superman
- Avatar
- Minecraft
- Inside Out
- F1

## Technologies

- Java
- `Scanner` for user input
- 2D arrays
- Methods
- Loops and conditional statements
- `switch` statement

## How to Run

1. Clone or download this repository.
2. Open the project in a Java IDE, or compile it from the terminal.
3. Run the `Main` class.

If using the standard Java entry point, the method should be declared as:

```java
public static void main(String[] args)
```

## Menu

1. Display Seats
2. Book Seat
3. Cancel Booking
4. Show all movies
5. Show number of available and booked seats
0. Exit

## Possible Improvements

The assignment also suggests these optional bonus features, which are not included in the current implementation:

- Let the user choose the number of rows and columns.
- Let the user enter the number of movies and their names.
- Display `Almost Full` when seat occupancy exceeds 80%.


## Author
Youssef Marey