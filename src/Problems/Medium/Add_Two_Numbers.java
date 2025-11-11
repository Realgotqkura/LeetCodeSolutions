package Problems.Medium;


import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Absolutely hate problems with custom objects inserted into it
 */

public class Add_Two_Numbers {

    public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode startNode = new ListNode(0);
        ListNode current = startNode;
        int carry = 0;

        while(l1 != null || l2 != null || carry != 0){
            int x = (l1 != null) ? l1.val : 0;
            int y = (l2 != null) ? l2.val : 0;
            int sum = x + y + carry;

            carry = sum / 10;
            current.next = new ListNode(sum % 10);
            current = current.next;

            if(l1 != null) l1 = l1.next;
            if(l2 != null) l2 = l2.next;
        }

        return startNode.next;
    }

    public void printNode(ListNode node){
        String printString = "[";

        ListNode lastNode = node;
        while(lastNode.next != null){
            printString += lastNode.val + ", ";
            lastNode = lastNode.next;
        }
        printString = printString.trim();
        printString += "]";

        System.out.println(printString);
    }

    //creates with random numbers
    public ListNode createNode(int numCount){

        ListNode nextNode = null;
        ListNode firstNode = null;

        for(int i = 0; i < numCount; i++){
            int randomNum = ThreadLocalRandom.current().nextInt(0, 10);
            if (firstNode == null) {
                firstNode = new ListNode(randomNum);
                continue;
            }else if(nextNode == null){
                firstNode.next = new ListNode(randomNum);
                nextNode = firstNode.next;
            }

            nextNode.next = new ListNode(randomNum);
            nextNode = nextNode.next;
        }

        return firstNode;
    }
}
