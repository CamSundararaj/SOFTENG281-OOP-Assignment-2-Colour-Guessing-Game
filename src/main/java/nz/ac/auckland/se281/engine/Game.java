package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public static String AI_NAME = "HAL-9000";

  // Track username
  private String namePlayer;

  // Tracks round numbering in a given game instance
  private int numberOfRounds;
  private int currentRoundNum;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    // Get name from passed array and print welcome message
    namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);

    // Begins round tracking fields
    this.numberOfRounds = numRounds;
    this.currentRoundNum = 1;
  }

  // Splits inputted message with 2 colours into an array as separate colour strings
  private String[] splitToArrayAndTrim(String input) {
    // Split input based on space separation
    String[] colourArray = input.split(" ");

    // Remove extra spaces from all colour strings
    for (String c : colourArray) {
      c.trim();
    }

    return colourArray;
  }

  // Checks only 2 colours (choice and guess) were input
  private boolean hasValidNumColourInputs(int colourArrLength) {
    return (colourArrLength == 2);
  }

  public void play() {
    // Tracking rounds base functionality
    MessageCli.START_ROUND.printMessage(currentRoundNum, numberOfRounds);
    currentRoundNum++; // Increment to next round in preparation

    // Prompt for user input
    MessageCli.ASK_HUMAN_INPUT.printMessage();

    // Reads input from user (Should be two colours) and removes extra spacing
    String input = Utils.scanner.nextLine();

    // Split input into choice and guess colours and remove spaces again
    String[] colours = splitToArrayAndTrim(input.trim());

    // Only continue if correct number of inputs are present.
    if (!hasValidNumColourInputs(colours.length)) {
      // If wrong number of inputs write error
      MessageCli.INVALID_HUMAN_INPUT.printMessage();
      return;
    }

    // Store inputted colours into variables, null if not a valid colour
    Colour humanChoiceColour = Colour.fromInput(colours[0]);
    Colour humanGuessColour = Colour.fromInput(colours[1]);

    // Prints the human's full move
    MessageCli.PRINT_INFO_MOVE.printMessage(namePlayer, humanChoiceColour, humanGuessColour);
  }

  public void showStats() {}
}
