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
  private int numberOfRounds = 0;
  private int currentRoundNum;

  // Keep track of player scores
  private int humanNumPoints;
  private int aiNumPoints;

  // Holds ai difficult model for given game
  private AiGameDifficulty gameAi;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    // Get name from passed array and print welcome message
    namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);

    // Begins round tracking fields
    this.numberOfRounds = numRounds;
    this.currentRoundNum = 1;

    // Set baseline 0 points for both players at start of new game
    humanNumPoints = 0;
    aiNumPoints = 0;

    // Creates gameAi depending on inputted difficulty using factory design pattern
    gameAi = DifficultyFactory.createAiDifficulty(difficulty);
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

  // Checks both inputted colours were actual colours
  private boolean hasInputtedValidColours(Colour choice, Colour guess) {
    return ((choice != null) || (guess != null));
  }

  // Continues looping through user input until two valid colours are found for the choice colour
  // and guess colour
  private Colour[] findValidColours() {
    // Variables to hold guess and choice colours. Array to return both values
    Colour humanGuessColour = null;
    Colour humanChoiceColour = null;
    Colour[] validatedColours = {humanChoiceColour, humanGuessColour};

    // Assumes inputted colours are not valid pass through loop
    boolean validColourPicks = false;

    // Continue looping until user inputs valid colours picks
    while (!validColourPicks) {
      // Prompt for user input
      MessageCli.ASK_HUMAN_INPUT.printMessage();

      // Reads input from user (Should be two colours) and removes extra spacing
      String input = Utils.scanner.nextLine();

      // Split input into choice and guess colours and remove spaces again
      String[] colours = splitToArrayAndTrim(input.trim());

      // Only continue if correct number of inputs are present. Otherwise reset
      if (!hasValidNumColourInputs(colours.length)) {
        // If wrong number of inputs write error
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        continue;
      }

      // Store inputted colours into variables, null if not a valid colour
      humanChoiceColour = Colour.fromInput(colours[0]);
      humanGuessColour = Colour.fromInput(colours[1]);

      // Only continue if inputted colours are not null. Otherwise reset
      if (!hasInputtedValidColours(humanChoiceColour, humanGuessColour)) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        continue;
      }

      // If not continue'd to next cycle colours must be valid
      validColourPicks = true;
    }

    // Set validated colours into array
    validatedColours[0] = humanChoiceColour;
    validatedColours[1] = humanGuessColour;

    return validatedColours;
  }

  // Finds whether the current round is a 'third' round
  private boolean isPowerRound() {
    return (currentRoundNum % 3 == 0);
  }

  // Compares human and ai choice and guess colours and determines point allocation
  private void scoreUpdate(
      Colour humanChoice, Colour humanGuess, Colour aiChoice, Colour aiGuess, Colour powerColour) {
    // Holds how many points were won in this given round
    int aiNumEarntPoints = 0;
    int humanNumEarntPoints = 0;

    // Adds up Ai's earnt points for given round
    if (aiGuess.equals(humanChoice)) {
      aiNumEarntPoints++;

      // If Ai guessed correctly, compare to power colour on power rounds
      if (isPowerRound() && aiGuess.equals(powerColour)) {
        // Earn 2 extra points on correct power round guess
        aiNumEarntPoints += 2;
      }
    }

    // Adds up human's earnt points for given round
    if (humanGuess.equals(aiChoice)) {
      humanNumEarntPoints++;

      // If human guessed correctly, compare to power colour on power rounds
      if (isPowerRound() && humanGuess.equals(powerColour)) {
        // Earn 2 extra points on correct power round guess
        humanNumEarntPoints += 2;
      }
    }

    // Adds earnt points to total
    humanNumPoints += humanNumEarntPoints;
    aiNumPoints += aiNumEarntPoints;

    // Output end of round info for human
    MessageCli.PRINT_OUTCOME_ROUND.printMessage(namePlayer, humanNumEarntPoints);
    MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, aiNumEarntPoints);
  }

  // If the game has started there is a non-zero round number
  private boolean currentGameRunning() {
    return (numberOfRounds != 0);
  }

  // Checks if game has finished as incremented round number will be higher than max
  private boolean gameHasFinished() {
    return (currentRoundNum > numberOfRounds);
  }

  public void play() {
    // If no game is running, print error no input prompt shows and end function
    if (!currentGameRunning()) {
      MessageCli.GAME_NOT_STARTED.printMessage();
      return;
    }

    // Tracking rounds base functionality
    MessageCli.START_ROUND.printMessage(currentRoundNum, numberOfRounds);

    // Use array for human colour input validation method and set to variables
    Colour[] humanChoiceAndGuessColours = findValidColours();
    Colour humanChoiceColour = humanChoiceAndGuessColours[0];
    Colour humanGuessColour = humanChoiceAndGuessColours[1];

    // Get Ai colours picks
    Colour aiChoiceColour = gameAi.getAiChoiceColour();
    Colour aiGuessColour = gameAi.getAiGuessColour(currentRoundNum);

    // Holds power colour for every third round
    Colour powerColour = null;

    // When power round, find random power colour and print every THIRD round
    if (isPowerRound()) {
      powerColour = Colour.getRandomColourForPowerColour();
      MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour);
    }

    // Prints the both player's full move
    MessageCli.PRINT_INFO_MOVE.printMessage(namePlayer, humanChoiceColour, humanGuessColour);
    MessageCli.PRINT_INFO_MOVE.printMessage(AI_NAME, aiChoiceColour, aiGuessColour);

    // Update scores and output round info. Handles Power Colour cases too
    scoreUpdate(humanChoiceColour, humanGuessColour, aiChoiceColour, aiGuessColour, powerColour);

    // Medium Ai needs most recent human guess for avoid last method
    // Large Ai needs most recent human guess for least used method as well as whether the ai won
    // for strategy toggling
    if (gameAi instanceof MediumAi) {
      ((MediumAi) gameAi).updateMediumStratInfo(humanChoiceColour);
    } else if (gameAi instanceof HardAi) {
      // Avoid last and Least used need most recent human choice and whether the ai earnt points for
      // toggling
      ((HardAi) gameAi)
          .updateHardStratInfo(humanChoiceColour, aiGuessColour.equals(humanChoiceColour));
    }

    currentRoundNum++; // Increment to next round after round finish

    // Output Summary if it was final round
    if (gameHasFinished()) {
      showStats();
    }
  }

  public void showStats() {
    // If no game is running, print error no stats to show and end function
    if (!currentGameRunning()) {
      MessageCli.GAME_NOT_STARTED.printMessage();
      return;
    }

    // Print players' points
    MessageCli.PRINT_PLAYER_POINTS.printMessage(namePlayer, humanNumPoints);
    MessageCli.PRINT_PLAYER_POINTS.printMessage(AI_NAME, aiNumPoints);

    // If summary was called from game ending
    if (gameHasFinished()) {
      // Print game is over
      MessageCli.PRINT_END_GAME.printMessage();

      // Print winner of game by point comparison
      if (humanNumPoints > aiNumPoints) {
        MessageCli.PRINT_WINNER_GAME.printMessage(namePlayer); // Human wins
      } else if (aiNumPoints > humanNumPoints) {
        MessageCli.PRINT_WINNER_GAME.printMessage(AI_NAME); // Ai wins
      } else {
        MessageCli.PRINT_TIE_GAME.printMessage(); // Human and Ai tie
      }

      // Reset game, no more rounds can be played
      numberOfRounds = 0;
    }
  }
}
