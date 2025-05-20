package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

// All Ai difficulties must choose a choice colour and guess colour
public interface AiGameDifficulty {
  Colour getAiChoiceColour();

  Colour getAiGuessColour(int numRound);
}
