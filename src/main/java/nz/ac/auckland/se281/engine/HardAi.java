package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class HardAi implements AiGameDifficulty {
  // Hard Ai uses 3 strategies
  private RandomStrategy randomStrategy;
  private AvoidLastStrategy avoidLastStrategy;

  public HardAi() {
    randomStrategy = new RandomStrategy();
    avoidLastStrategy = new AvoidLastStrategy();
  }

  // Ai's own choice is always random
  public Colour getAiChoiceColour() {
    return Colour.getRandomColourForAi();
  }

  // Hard Ai uses 3 strategies in guessing colours
  public Colour getAiGuessColour(int numRound) {
    if (numRound <= 2) {
      return randomStrategy.decideNextAiGuess();
    } else if (numRound == 3) {
      // Round 3 uses least used strategy then changes dynamically thereafter
      // Default Red used will change to strategy
      return Colour.RED;
    } else {
      // Default Red used will change to strategy
      return Colour.RED;
    }
  }
}
