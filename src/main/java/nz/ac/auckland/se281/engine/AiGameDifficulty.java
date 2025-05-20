package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

// All Ai difficulties choose their colour randomly, and guess on given strategy
public abstract class AiGameDifficulty {
  // Returns Ai's random colour pick same across all difficulties
  public Colour getAiChoiceColour() {
    return Colour.getRandomColourForAi();
  }

  // Ai guess is made depending on the strategy of the given difficulty on a given round
  public abstract Colour getAiGuessColour(int numRound);
}
