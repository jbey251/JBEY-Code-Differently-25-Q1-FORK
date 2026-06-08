package com.codedifferently.lesson12;

public class Stack {
  private ListNode
      top; // The reference variable that points to whichever node is at the top of the stack. Right

  // now, it's null.

  public Stack() {
    this.top = null; // Sets top to null. It will eventually become the tail.
  }

  public void push(int value) {
    ListNode newNode =
        new ListNode(
            value,
            top); // Sets value to an int & top to the next reference from the ListNode constructor.
    top = newNode; // Assigns the newNode value variable to top, or head. This will keep moving the
    // more you keep pushing.
  }

  public int pop() {
    if (isEmpty()) { // Uses the isEmpty() method we made to see if that specific element is there.
      // If top is null, or true, throw an exception.
      throw new RuntimeException("Stack is empty");
    }
    // else...
    int value = top.val; // Takes the value from the previous top .push() number.
    top = top.next; // Takes the next pointer and makes it top.
    return value; // Returns the top/head value.
  }

  // This method simply shows what's there.
  public int peek() {
    if (isEmpty()) {
      throw new RuntimeException("Stack is empty");
    }
    return top.val;
  }

  // returns true is top is null.
  public boolean isEmpty() {
    return top == null;
  }
}
