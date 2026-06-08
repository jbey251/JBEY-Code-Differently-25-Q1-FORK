import { ListNode } from './list_node.js'; // importing from .js automatically converts to .ts.

export class Stack {
  private top: ListNode | undefined;

  constructor() {
    this.top = undefined;
  }

  push(value: number): void {
    const newNode: ListNode | undefined = new ListNode(value);
    newNode.next = this.top; // Assigns top, or the head, to the current node, aka the node that the new head is supposed to be pointing at.
    this.top = newNode; // Replaces the current value top with newNode.
  }

  pop(): number | undefined {
    // Edge case. If a node doesn't exist, return undefined.
    if (!this.top) return undefined;

    // value equals the number from val inside the top ListNode.
    const value = this.top.val;
    // if this.top.next exists, then assign this.top.next to this.top, else return undefined.
    // .next becomes top because we're popping the head.
    // Old head exists in memory just briefly.
    this.top = this.top.next ? this.top.next : undefined;
    return value;
  }

  // We don't just return this.top because it's a full node object.
  peek(): number {
    if (!this.top) throw new Error('Stack is empty');
    return this.top.val;
  }

  isEmpty(): boolean {
    return this.top === undefined;
  }
}