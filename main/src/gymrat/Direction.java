package gymrat;

/*
 * AI Assistance Declaration:
 * The structure of the Direction enum, specifically the fromString method, were reviewed by the assistance of AI
 * The implementation is fully understood and verified by the author
 */

public enum Direction{

    // Four Directions for player
    NORTH, SOUTH, EAST, WEST;


    /**
     * Convert the player's input text to a direction
     * Handle the input(null, empty, unexpected ) -> null
     * return the matching direction, if it doesnt match any direction, return null
     *
     * @param text The string will be converted to direction
     * @return The matching Direction or null(if its not match)
     */
    public static Direction fromString(String text) {

        if(text==null || text.trim().isEmpty()){
            return null;
        }

        String cleanText=text.trim().toUpperCase();
        for(Direction direction:values()){
            if(direction.name().equals(cleanText)){
                return direction;
            }
        }
        return null;
    }
}
