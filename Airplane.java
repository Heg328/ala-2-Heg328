/**
 * Airplane class to represent an airplane
 * @author: Helen Guevara
 */

import java.io.File;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

public class Airplane{
    //data member
    private char [][] seatMap;

    /**
     * Default constructor that creates a 2D array initializing a 9x8 seat map
     * All seats are marked as available ('.')
     */
    public Airplane(){
        seatMap = new char [9][8];
        for(int i=0; i<seatMap.length; i++){
            for(int j=0; j<seatMap[i].length; j++){
                seatMap[i][j] = '.';
            }
        }
    }

    /**
     * Constructor that creates an airplane and loads array from a file
     * If file can't be read, all seats are initialized to ('.')
     * @param filename the name of file holding seat map data
     */
    public Airplane(String filename){
        seatMap = new char [9][8];
        readMap(filename);
    }

    /**
     * Reads seat map data from file which is represented as a single character
     * If file isn't found, all seats are initialized to ('.')
     * @param filename the name of file holding seat map data
     * 
     */
    private void readMap(String filename){
        //open file
        File file = new File(filename);
        try{
            Scanner readFile = new Scanner(file);
            for(int i=0; i<seatMap.length; i++){
                for(int j=0; j<seatMap[i].length; j++){
                    seatMap[i][j] = readFile.next().charAt(0);
                }
            }
            readFile.close();
        }
        catch(FileNotFoundException e){
            for(int i=0; i<seatMap.length; i++){
                for(int j=0; j<seatMap[i].length; j++){
                    seatMap[i][j] = '.';
                }
            }
        }
    }

    /**
     * Validates a seat number format which consist of a row number (1-9) and column letter (A-H)
     * @param seatNumber the seat number to validate
     * @return true if seat number is valid
     * @throws InvalidSeatException if seat number format is invalid
     */
    public boolean checkSeatNumber(String seatNumber)
                    throws InvalidSeatException{
        if(seatNumber.matches("[1-9][A-H]")){
            return true;
        }
        throw new InvalidSeatException("Invalid Seat number (row[1-9]column[A-H]). Please try again.");
    }

    /**
     * Reserves seat if it's avaliable
     * @param seatNumber the seat number to reserve
     * @return true if seat number was successfully reserved, false if not
     * @throws InvalidSeatException if seat number format is invalid
     */
    public boolean reserveSeat(String seatNumber)
                    throws InvalidSeatException{
        //valid seat number
        if(checkSeatNumber(seatNumber)){
            int row = seatNumber.charAt(0) - '1';
            int col = seatNumber.charAt(1) - 'A';
            //free spot
            if(seatMap[row][col] == '.'){
                seatMap[row][col] = 'X';
                return true;
            }
            //already reserved
            return false;
        }
        return false; 
    }

    /**
     * Frees a reserved seat, making it available for reservation
     * @param seatNumber the seat number to free
     * @return true if seat number was successfully freed, false if not
     * @throws InvalidSeatException if seat number format is invalid
     */
    public boolean freeSeat(String seatNumber)
                    throws InvalidSeatException{
        //valid seat number
        if(checkSeatNumber(seatNumber)){
            int row = seatNumber.charAt(0) - '1';
            int col = seatNumber.charAt(1) - 'A';
            //reserved seat
            if(seatMap[row][col] == 'X'){
                seatMap[row][col] = '.';
                return true;
            }
            //already free
            return false;
        }
        return false; 
    }

    /**
     * Saves current seat map to file
     * Each seat state is written as a character then a space, each row is written on a seperate line
     * @param filename the name of the file to save seat map to
     */
    public void saveMap(String filename){
        File file = new File(filename);
        try{
            PrintWriter writerFile = new PrintWriter(file);
            for(int i=0; i<seatMap.length; i++){
                for(int j=0; j<seatMap[i].length; j++){
                    writerFile.print(seatMap[i][j] + " ");
                }
                //new line after one row
                writerFile.println();
            }
            writerFile.close();
        }
        catch(FileNotFoundException e){
            System.out.println("Error in writing to " + filename);
        }
    }

    /**
     * toString method
     * @return a formatted string representing the sea map
     */
    public String toString(){
        String out = "\tA\tB\tC\tD\tE\tF\tG\tH\n";
        for(int i=0; i<seatMap.length; i++){
            out += (i+1) + "\t";
            for(int j=0; j<seatMap[i].length; j++){
                out += seatMap[i][j] + "\t";
            }
            out += "\n";
        }
        return out;
    }

}