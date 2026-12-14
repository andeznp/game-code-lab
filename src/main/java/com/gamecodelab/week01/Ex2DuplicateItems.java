package com.gamecodelab.week01;

import java.util.List;

/**
 * Exercise 2: does the inventory contain the same item twice?
 *
 * The slow version compares every item with every other item: O(n^2).
 * Your job: write an O(n) version using a HashSet.
 */
public class Ex2DuplicateItems {

    /** O(n^2): a loop inside a loop. */
    public static boolean hasDuplicateSlow(List<String> items) {
        for (int i = 0; i < items.size(); i++) {
            for (int j = i + 1; j < items.size(); j++) {
                if (items.get(i).equals(items.get(j))) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Goal: O(n). Hint: Set.add returns false when the item is already there. */
    public static boolean hasDuplicateFast(List<String> items) {
        // TODO (exercise 2)
        throw new UnsupportedOperationException("Exercise 2: not done yet");
    }
}
