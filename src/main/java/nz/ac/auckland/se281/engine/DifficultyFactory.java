package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;

public class DifficultyFactory {
  // Design Pattern Factory to create game ai difficulty (Easy, Medium, or Hard)
  public static AiGameDifficulty createAiDifficulty(Difficulty diff) {
    // There are 3 levels of difficulty that could be created so factory return respective ai based
    // on inputted difficulty
    if (diff.equals(Difficulty.EASY)) {
      return new EasyAi();
    } else if (diff.equals(Difficulty.MEDIUM)) {
      return new MediumAi();
    } else {
      return new HardAi();
    }
  }
}
