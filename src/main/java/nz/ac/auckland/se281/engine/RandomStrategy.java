package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class RandomStrategy implements Strategy {
  // Random Strategy will guess randomly
  @Override
  public Colour decideNextAiGuess() {
    return Colour.getRandomColourForAi();
  }
}
