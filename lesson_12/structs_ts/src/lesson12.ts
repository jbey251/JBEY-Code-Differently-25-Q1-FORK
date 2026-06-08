import { ListNode } from './list_node.js';

export class Lesson12 {
  /**
   * Provide the solution to LeetCode 3062 here:
   * https://github.com/yang-su2000/Leetcode-algorithm-practice/tree/master/3062-winner-of-the-linked-list-game
   */
  public gameResult(head: ListNode | null): string { // head parameter type may be ListNode or null.
    if (!head || !head.next) return 'No game.'; // Edge case. If the list is empty or has only 1 node, then return 'Tie'.

    // The variables can be ListNode or it can be null, but the types must be declared before they change.
    let evenNode: ListNode | null = head;
    let oddNode: ListNode | null = head.next;

    let evenTeamScore = 0;
    let oddTeamScore = 0;

    while (evenNode && oddNode) {
      // Lets you play with evenVal & oddVal variables.
      const evenVal = evenNode.val;
      const oddVal = oddNode.val;

      if (evenVal > oddVal) {
        evenTeamScore++;
      } else if (oddVal > evenVal) {
        oddTeamScore++;
      } else {
        evenTeamScore++;
        oddTeamScore++;
      }
      
      // If next exists, go to the next chain or return undefined.
      // If the left side is null or undefined, use the right side instead.
      evenNode = evenNode.next?.next ?? null;
      if (evenNode) { // If evenNode still exists...
        oddNode = evenNode.next ?? null; // Set oddNode next to the current evenNode Node.
      }
    }

    if (evenTeamScore === oddTeamScore) {
      return 'Tie';
    } else if (evenTeamScore > oddTeamScore) {
      return 'Even';
    } else {
      return 'Odd';
    }
  }
}
