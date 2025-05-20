package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class LeastUsedStrategy implements Strategy {
  // Use array to track how many times
  private int[] colourCount = {0, 0, 0, 0}; // Red Green Blue Yellow - Canonical Order

  // Refers index in canonical colour array to respective colour
  private Colour indexToColour(int index) {
    // Links an index in the colour array to which colour that number represents how many times it
    // has appeared
    if (index == 0) {
      // Red is canon 1 - Index 0
      return Colour.RED;
    } else if (index == 1) {
      // Green is canon 2 - Index 1
      return Colour.GREEN;
    } else if (index == 2) {
      // Blue is canon 3 - Index 2
      return Colour.BLUE;
    } else {
      // Yellow is canon 4 - Index 3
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
    // Increments respective array position based on which colour was input
    if (col.equals(Colour.RED)) {
      // Index 0 refers to Red - Canon 1
      colourCount[0]++;
    } else if (col.equals(Colour.GREEN)) {
      // Index 1 refers to Green - Canon 2
      colourCount[1]++;
    } else if (col.equals(Colour.BLUE)) {
      // Index 2 refers to Blue - Canon 3
      colourCount[2]++;
    } else if (col.equals(Colour.YELLOW)) {
      // Index 3 refers to Yellow - Canon 4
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
