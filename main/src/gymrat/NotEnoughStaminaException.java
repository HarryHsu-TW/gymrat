package gymrat;
/*
 * AI Assistance Declaration:
 * The use of super(message) in this class was explained with the assistance of AI
 * The implementation is fully understood and verified by the author
 */


public class NotEnoughStaminaException extends Exception {
    /**
     * Creates an exception with a message for the player
     * @param message The explanation shown to the player
     */
    public NotEnoughStaminaException(String message){

        // save the message into Exception
        super(message);
    }
}
