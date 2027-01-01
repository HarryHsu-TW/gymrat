package gymrat;

import java.util.Scanner;

/**
 * read the input text and convert into a command
 */
public class Parser {

    private final Scanner scanner;

    public Parser(){
        this.scanner=new Scanner(System.in);
    }

    /**
     * Convert input line into a Command.
     *
     * @return the command typed by the player
     */
    public Command getCommand() {
        System.out.print(">>");

        //if input is closed by user(CTRL+D), quit the game
        if (!scanner.hasNextLine()) {
            return new Command(CommandWord.QUIT, null);
        }
        //split by the space, two parts, first for action, second for target
        String[] words = scanner.nextLine().trim().split("\\s+", 2);
        CommandWord commandWord = CommandWord.fromString(words[0]);

        String secondWord = null;
        if (words.length > 1) {
            secondWord = words[1];
        }
        return new Command(commandWord, secondWord);
    }
}
