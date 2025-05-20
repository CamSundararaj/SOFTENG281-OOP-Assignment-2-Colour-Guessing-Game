package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class HardAi extends AiGameDifficulty {
  // Hard Ai uses 3 strategies
  private RandomStrategy randomStrategy;
  private AvoidLastStrategy avoidLastStrategy;
  private LeastUsedStrategy leastUsedStrategy;
  private boolean wonLast;

  public HardAi() {
    randomStrategy = new RandomStrategy();
    avoidLastStrategy = new AvoidLastStrategy();
    leastUsedStrategy = new LeastUsedStrategy();
    wonLast = false;
  }

  // Game can set which colour that the avoid last strategy should avoid
  public void updateHardStratInfo(Colour mostRecentHumanChoiceColour, boolean aiWon) {
    avoidLastStrategy.setLastHumanChoice(mostRecentHumanChoiceColour);
    leastUsedStrategy.incrementColCount(mostRecentHumanChoiceColour);
    wonLast = aiWon;
  }

  // Toggle between Avoid last and least used strategies
  private void switchStrategy() {
    if (currentStrategy instanceof LeastUsedStrategy) {
      setStrategy(avoidLastStrategy);
    } else {
      setStrategy(leastUsedStrategy);
    }
  }

  // Hard Ai uses 3 strategies in guessing colours
  @Override
  public Colour getAiGuessColour(int numRound) {
    if (numRound <= 2) {
      // First 2 rounds use random strategy
      setStrategy(randomStrategy);
    } else if (numRound == 3) {
      // Round 3 uses least used strategy then changes dynamically thereafter
      setStrategy(leastUsedStrategy);
    } else if (!wonLast) {
      // If lost previously toggle to other strategy. Between Avoid last and Least used
      switchStrategy();
    }

    return currentStrategy.decideNextAiGuess();
  }
}
