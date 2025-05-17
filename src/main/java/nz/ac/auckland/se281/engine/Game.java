package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;

public class Game {
  public static String AI_NAME = "HAL-9000";

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    // Get name from passed array and print welcome message
    String namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);

    // Track rounds base functionality
    MessageCli.START_ROUND.printMessage("1", numRounds);
  }

  public void play() {}

  public void showStats() {}
}
