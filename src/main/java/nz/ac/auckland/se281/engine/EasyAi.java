package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class EasyAi implements AiGameDifficulty {
  // Easy Ai only works on the random strategy
  private RandomStrategy randomStrategy;

  public EasyAi() {
    this.randomStrategy = new RandomStrategy();
  }

  // Returns Ai's random colour pick
  public Colour getAiChoiceColour() {
    return Colour.getRandomColourForAi();
  }

  // Returns Ai's random strategy guess on player's pick
  public Colour getAiGuessColour(int numRound) {
    return randomStrategy.decideNextAiGuess();
  }
}
