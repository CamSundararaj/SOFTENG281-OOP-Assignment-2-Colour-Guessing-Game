package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public interface Strategy {
  // All strategies need to return the Ai's guess based on that strategy
  Colour decideNextAiGuess();
}
