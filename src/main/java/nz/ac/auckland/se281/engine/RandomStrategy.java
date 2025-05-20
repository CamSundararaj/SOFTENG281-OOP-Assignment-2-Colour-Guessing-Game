package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class RandomStrategy {
  // Random Strategy will guess randomly
  public Colour decideNextAiGuess() {
    return Colour.getRandomColourForAi();
  }
}
