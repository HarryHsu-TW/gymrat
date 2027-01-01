package gymrat;

public class Command {
    //    actions for player
    private final CommandWord commandWord;

    //    target for action or null(if there is no)
    private final String secondWord;


    public Command(CommandWord commandWord, String secondWord){
        this.commandWord=commandWord;
        this.secondWord=secondWord;
    }

    /**
      * @return the command word
     */
    public CommandWord getCommandWord(){
        return commandWord;
    }

    /**
     * @return the target
     */
    public String getSecondWord(){
        return secondWord;
    }

    /**
     * @return if there is a second word
     */
    public boolean hasSecondWord(){
        return secondWord!=null;
    }


}
