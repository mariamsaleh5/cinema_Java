package org.example;

import java.util.Scanner;


public class Main {
    public static void display_seats(char [][] arr){
        for (int i=0;i< arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();

        }
    }

    public static void Book_seat(String seat,char [][] arr) {
        int row=seat.charAt(0)-'0';

        int col=seat.charAt(1)-'0';
        if (col<1||col>arr[0].length|row<1||row> arr.length){
            System.out.println("invalid seat");
            return;
        }
        row--;
        col--;
        if (arr[row][col] == 'X') {
            System.out.println("Seat already booked.");
            return;
        }
        arr[row][col]='X';
        System.out.println("seat in row "+(row+1)+" and in col "+(col+1)+" is booked");
    }
    public static void cancel_book(String seat,char [][] arr) {
        int row=seat.charAt(0)-'0';
        int col=seat.charAt(1)-'0';
        if (col<1||col>arr[0].length|row<1||row> arr.length){
            System.out.println("invalid seat");
            return;
        }
        row--;
        col--;
        if (arr[row][col] == 'O') {
            System.out.println("Seat is already available.");
            return;
        }
        arr[row][col]='O';
        System.out.println("seat in row "+(row+1)+" and in col "+(col+1)+" is canceled");
    }


    public static  void show_movies(String [] arr){
        for(int i=0;i< arr.length;i++){
            System.out.println("movie "+(i+1) +" : "+arr[i]);
        }
    }

    public static  void vaild_seat(char [][] arr){
        int available=0;
        int booked=0;
        for (int i=0;i< arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(arr[i][j] !='X') {
                 available++;
                }
                else{
                    booked++;
                }
            }
        }
        System.out.println("booked is: "+booked);
        System.out.println("avalible is: "+available);

    }
    public static void full(char [][] arr){
        int booked=0;
        int total= arr.length*arr[0].length;

        for (int i=0;i< arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(arr[i][j] =='X') {
                    booked++;
                }

            }
        }
        double full=(double) booked/total;
        if(full>=0.8){
            System.out.println("Almost Full");
        }

    }


    public static  void main(String[] args) {

        Scanner scanner =new Scanner(System.in);
        System.out.println("enter rows");
        int r= scanner.nextInt();
        System.out.println("enter cols");
        int c=scanner.nextInt();
        char[][] seats = new char[r][c];

        System.out.println("enter num of movies :");
        int m= scanner.nextInt();
        scanner.nextLine();
        String[] movieNames = new String[m];
        System.out.println("enter the "+m+" movies");
        for (int i=0;i<movieNames.length;i++){
            System.out.println("enter the " +(i+1)+ " movie :");
            String movie=scanner.nextLine();
            movieNames[i]=movie;
        }


        // start
        for (int i=0;i< seats.length;i++){
            for(int j=0;j<seats[i].length;j++){
                seats[i][j]='O';
            }
        }


        int choice;
        do{

            System.out.println("1. Display Seats\n" +
                    "2. Book Seat\n" +
                    "3. Cancel Booking\n" +
                    "4. Show all movies.\n" +
                    "5. Show number of available and booked seats\n" +
                    "0. Exit");
           System.out.println("enter your choice from menu");
           choice=scanner.nextInt();
            scanner.nextLine();
            switch(choice){
                case 1:
                    display_seats(seats);
                    break;
                case 2:
                    System.out.println("enter seat you want to book");
                    String booked=scanner.nextLine();
                    Book_seat(booked,seats);
                    full(seats);
                    break;
                case 3:
                    System.out.println("enter seat you want to cancel");
                    String cancel_book=scanner.nextLine();
                    cancel_book(cancel_book,seats);
                    break;

                case 4:
                    System.out.println("all movies is :");
                    show_movies(movieNames);
                    break;



                case 5:
                    System.out.println("available seats :");
                    vaild_seat(seats);
                    break;

                case 0:
                    System.out.println("exit program ....good bye");
                    break;

            }

        }while (choice !=0);



    }
}