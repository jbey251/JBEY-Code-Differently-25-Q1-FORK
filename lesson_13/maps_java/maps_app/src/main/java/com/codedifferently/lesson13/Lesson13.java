package com.codedifferently.lesson13;
import java.util.HashMap;

public class Lesson13 {
  
  /**
   * Provide the solution to LeetCode 3146 here:
   * https://leetcode.com/problems/permutation-difference-between-two-strings
   */
  public int findPermutationDifference(String s, String t) {
    var permDiff = new HashMap<Character, Integer>();

    for (var i = 0; i < s.length(); i++) {
      permDiff.put(s.charAt(i), i);
    }

    // At this point, the first loop is {0=1};
    // We can now play with the key & value.

    int sum = 0;

    for (var i = 0; i < t.length(); i++) {
      sum += Math.abs(i - permDiff.get(t.charAt(i))); // Gets the value from key, subtracts...
    }
    return sum;
  }
}
