package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;

public class Game {
  public static String AI_NAME = "HAL-9000";

  // Tracks round numbering in a given game instance
  private int numberOfRounds;
  private int currentRoundNum;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    // Get name from passed array and print welcome message
    String namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);

    // Begins round tracking fields
    this.numberOfRounds = numRounds;
    this.currentRoundNum = 1;
  }

  public void play() {
    // Tracking rounds base functionality
    MessageCli.START_ROUND.printMessage(currentRoundNum, numberOfRounds);
    currentRoundNum++; // Increment to next round
  }

  public void showStats() {}
}
