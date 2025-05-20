package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class LeastUsedStrategy implements Strategy {
  // Use array to track how many times
  private int[] colourCount = {0, 0, 0, 0}; // Red Green Blue Yellow - Canonical Order

  // Refers index in canonical colour array to respective colour
  private Colour indexToColour(int index) {
    if (index == 0) {
      return Colour.RED;
    } else if (index == 1) {
      return Colour.GREEN;
    } else if (index == 2) {
      return Colour.BLUE;
    } else {
      return Colour.YELLOW;
    }
  }

  // Finds index of the lowest value in the colour array
  // Lowest value is index of least used colour
  private int findIndexOfLowestInArray() {
    int lowestIndex = 0; // Assume first indexed colour is least used

    for (int i = 1; i < colourCount.length; i++) {
      // Compares down canonical order if equal lower index is taken (no =)
      if (colourCount[i] < colourCount[lowestIndex]) {
        lowestIndex = i;
      }
    }

    return lowestIndex;
  }

  // Update respective colour count depending on human's last choice colour
  public void incrementColCount(Colour col) {
    if (col.equals(Colour.RED)) {
      colourCount[0]++;
    } else if (col.equals(Colour.GREEN)) {
      colourCount[1]++;
    } else if (col.equals(Colour.BLUE)) {
      colourCount[2]++;
    } else if (col.equals(Colour.YELLOW)) {
      colourCount[3]++;
    }
  }

  // Returns whatever colour the human has picked the fewest number of times
  @Override
  public Colour decideNextAiGuess() {
    // Returns the colour chosen least in canonical order
    return indexToColour(findIndexOfLowestInArray());
  }
}
