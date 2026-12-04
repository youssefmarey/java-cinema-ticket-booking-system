package org.example;


import java.util.Scanner;

public class Main {
    Scanner scan = new Scanner(System.in);

    void getMenu() {
        System.out.println("1. Display Seats");
        System.out.println("2. Book Seat");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Show all movies");
        System.out.println("5. Show number of available and booked seats");
        System.out.println("0. Exit");
    }

    void displaySeats(char[][] seats) {
        for (char[] row : seats) {
            for (char col : row) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }

    void manageSeat(char[][] seats, boolean isBooking) {
        System.out.print("Enter The seat Number: ");
        int seatNumber = scan.nextInt();
        int row = (seatNumber / 10) - 1;
        int column = (seatNumber % 10) - 1;
        if (row < 0 || row >= 5 || column < 0 || column >= 6) {
            System.out.println("Invalid Seat");
        } else if (seats[row][column] == 'X' && isBooking) {
            System.out.println("Seat Already Booked");
        } else if (seats[row][column] == 'O' && !isBooking) {
            System.out.println("Seat Already Not Booked");
        } else if (isBooking) {
            seats[row][column] = 'X';
            System.out.println("Seat booked successfully!");
        } else {
            seats[row][column] = 'O';
            System.out.println("Seat canceled successfully!");
        }
    }
    void showMovies(String[] movies) {
        for(String movie : movies) {
            System.out.println(movie);
        }
    }
    void showStatistics(char[][] seats) {
        int availableSeats = 0;
        int bookedSeats = 0;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if(seats[i][j] == 'O') {
                    availableSeats++;
                }else {
                    bookedSeats++;
                }
            }
        }
        System.out.println("AvailableSeats: " + availableSeats);
        System.out.println("BookedSeats: " + bookedSeats);
    }


    void main() {

        char[][] seats = new char[5][6];
        String[] movieNames = {"Superman", "Avatar", "Minecraft", "Inside Out", "F1"};

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }

        int option;
        do {
            getMenu();
            System.out.print("Choose Option: ");
            option = scan.nextInt();
            switch (option) {
                case 1:
                    displaySeats(seats);
                    break;
                case 2:
                    manageSeat(seats, true);
                    break;
                case 3:
                    manageSeat(seats, false);
                    break;
                case 4:
                    showMovies(movieNames);
                    break;
                case 5:
                    showStatistics(seats);
                    break;
                case 0:
                    System.out.println("GoodBye");
                    break;
                default:
                    System.out.println("Invalid Option");
            }

        } while (option != 0);


    }
}

