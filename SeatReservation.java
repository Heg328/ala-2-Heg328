/**
 * The SeatReservation class reserves and frees up seats on an airplane
 * also loads seat data from "seatsmap.txt" and saves changes to the file
 * 2025-09-07
 * @author: Helen Guevara
 */

import java.util.Scanner;
import java.util.InputMismatchException;

public class SeatReservation{
    public static void main(String[] args){
        Scanner keyboard = new Scanner(System.in);
        int operation = 0;
        Airplane myAirplane = new Airplane("seatsmap.txt");
        do{
            System.out.println(myAirplane);
            System.out.println("Select an operation:");
            System.out.println("1: reserve a seat");
            System.out.println("2: free a seat");
            System.out.println("3: quit");
            try{
                operation = keyboard.nextInt();
                String seatNumber;
                switch(operation){
                    //reserve
                    case 1:
                        System.out.println("Enter a seat number:");
                        seatNumber = keyboard.next();
                        if(myAirplane.reserveSeat(seatNumber)){
                            System.out.println(seatNumber + " successfully reserved.");
                        }
                        //already reserved
                        else{
                            System.out.println(seatNumber + " already reserved.");
                        }
                        break;
                    //free
                    case 2:
                        System.out.println("Enter a seat number:");
                        seatNumber = keyboard.next();
                        if(myAirplane.freeSeat(seatNumber)){
                        System.out.println(seatNumber + " successfully freed.");
                        }
                        //already free
                        else{
                            System.out.println(seatNumber + " already free.");
                        }
                        break;
                    //quit
                    case 3:
                        myAirplane.saveMap("seatsmap.txt");
                        break;
                    default:
                        System.out.println("Invalid operation (1-3).");
                }
            }
            catch(InvalidSeatException e){
                System.out.println(e.getMessage());
            }
            catch(InputMismatchException e){
                System.out.println("Invalid input operation");
                keyboard.next();
            }
        } while(operation != 3);
    }
}