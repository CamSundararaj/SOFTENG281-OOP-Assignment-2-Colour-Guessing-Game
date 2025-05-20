package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class MediumAi implements AiGameDifficulty {
  // Medium Ai uses 2 strategies
  private RandomStrategy randomStrategy;
  private AvoidLastStrategy avoidLastStrategy;

  public MediumAi() {
    this.randomStrategy = new RandomStrategy();
    this.avoidLastStrategy = new AvoidLastStrategy();
  }

  // Game can set which colour that the avoid least strategy should avoid
  public void updateAvoidLastColour(Colour mostRecentHumanChoiceColour) {
    avoidLastStrategy.setLastHumanChoice(mostRecentHumanChoiceColour);
  }

  public Colour getAiChoiceColour() {
    // Ai choice is still random
    return Colour.getRandomColourForAi();
  }

  public Colour getAiGuessColour(int numRound) {
    // Round 1 is random strategy, every subsequent round is avoid last strategy
    if (numRound == 1) {
      return randomStrategy.decideNextAiGuess();
    } else {
      return avoidLastStrategy.decideNextAiGuess();
    }
  }
}
