package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class EasyAi extends AiGameDifficulty {
  // Easy Ai only works on the random strategy
  private RandomStrategy randomStrategy;

  public EasyAi() {
    this.randomStrategy = new RandomStrategy();
  }

  // Returns Ai's random strategy guess on player's pick
  @Override
  public Colour getAiGuessColour(int numRound) {
    setStrategy(randomStrategy);

    return currentStrategy.decideNextAiGuess();
  }
}
