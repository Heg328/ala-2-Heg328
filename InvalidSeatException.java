/**
 * InvalidSeatException class for handling invalid seat number errors
 * subclass of Exception 
 * @author: Helen Guevara
 */
public class InvalidSeatException extends Exception{

    /**
     * Default constructor that creates an InvalidSeatException
     * Default message is created "Invalid Seat Number."
     */
    public InvalidSeatException(){
        super("Invalid Seat Number.");
    }

    /**
     * Constructor that creates an InvalidSeatException with a custom message
     * @param message the custom error message 
     */
    public InvalidSeatException(String message){
        super(message);
    }
}