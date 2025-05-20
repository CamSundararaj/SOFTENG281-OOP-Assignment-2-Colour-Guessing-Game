package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class EasyAi {
  // Returns Ai's random colour pick
  public Colour getAiChoiceColour() {
    return Colour.getRandomColourForAi();
  }

  // Returns Ai's random guess on player's pick
  public Colour getAiGuessColour() {
    return Colour.getRandomColourForAi();
  }
}
