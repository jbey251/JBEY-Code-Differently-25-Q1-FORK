package com.codedifferently.lesson12;

public class Lesson12 {

  /**
   * Provide the solution to LeetCode 3062 here:
   * https://github.com/yang-su2000/Leetcode-algorithm-practice/tree/master/3062-winner-of-the-linked-list-game
   */
  public String gameResult(ListNode head) {
    ListNode evenNode = head;
    ListNode oddNode = head.next;
    int oddTeamScore = 0;
    int evenTeamScore = 0;

    while (evenNode != null && oddNode != null) { // "oddNode != null" is checking the edge case.

      if (evenNode.val > oddNode.val) {
        evenTeamScore++;
      } else if (oddNode.val > evenNode.val) {
        oddTeamScore++;
      } else {
        evenTeamScore++;
        oddTeamScore++;
      }

      // Setting up the nodes for the next loop.
      evenNode =
          evenNode
              .next
              .next; // Skips over the node in front of it an assigns the node after it to evenNode
      // for the next loop.
      if (evenNode != null) {
        oddNode =
            evenNode.next; // Assigns the node just after evenNode to oddNode for the next loop.
      }
    }

    // Returns values based on the current standings.
    if (evenTeamScore == oddTeamScore) {
      return "Tie";
    } else if (evenTeamScore > oddTeamScore) {
      return "Even";
    } else {
      return "Odd";
    }
  }
}
