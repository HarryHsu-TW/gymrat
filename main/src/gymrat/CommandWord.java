package gymrat;

public enum CommandWord {

    /* All valid command words for player
     * "UNKNOWN" for handling the un-valid input
     */
    GO, LOOK, TAKE, DROP, USE, INTERACT, INVENTORY, HELP, QUIT, UNKNOWN;

    /**
     * @param text The command word from player
     * @return The matching command word or UNKNOWN(if its not match)
     */


    public static CommandWord fromString(String text){
        if(text==null || text.trim().isEmpty()){
            return UNKNOWN;
        }

        String cleanText=text.trim().toUpperCase();
        for(CommandWord commandword:values()){

            //"UNKNOWN" is only for un-valid input
            if(commandword!=UNKNOWN && commandword.name().equals(cleanText)){
                return commandword;
            }
        }
        return UNKNOWN;
    }
}

