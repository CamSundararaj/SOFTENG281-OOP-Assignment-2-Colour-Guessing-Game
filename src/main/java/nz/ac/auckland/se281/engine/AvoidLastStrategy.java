package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class AvoidLastStrategy {
  // Holds most recent human player's choice
  private Colour lastHumanChoice;

  // Used to update human's most recent choice
  public void setLastHumanChoice(Colour col) {
    lastHumanChoice = col;
  }

  public Colour decideNextAiGuess() {
    // Returns ai guess that excludes the human's most recent choice
    return Colour.getRandomColourExcluding(lastHumanChoice);
  }
}
