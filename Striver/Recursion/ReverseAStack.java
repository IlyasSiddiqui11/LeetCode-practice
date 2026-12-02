package Striver.Recursion;

import java.util.Stack;

public class ReverseAStack {
    public static void reverse(Stack<Integer> stack){
        if (stack.isEmpty()) {
            return;
        }
        int temp = stack.pop();
        reverse(stack);
        insertAtBottom(stack, temp);
    }

    public static void insertAtBottom(Stack<Integer> stack, int ele){
        if (stack.isEmpty()) {
            stack.push(ele);
            return;
        }
        int topEle = stack.pop();
        insertAtBottom(stack, ele);
        stack.push(topEle);
    }
}
