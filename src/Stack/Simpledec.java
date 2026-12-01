package Stack;

import java.util.Stack;

public class Simpledec {
    public static void main(String[]args){
        int[] arr = {2, 3, 5, 6, 4};
        Stack<Integer> s1 = new Stack<>();
        //decreasing order

        for (int i = 0; i < arr.length; i++) {
            while (!s1.isEmpty() && s1.peek() < arr[i]) {
                s1.pop();
            }
            s1.push(arr[i]);
        }
        //increasing order

        Stack<Integer> s2 = new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!s1.isEmpty() && s2.peek()>arr[i]){
                s2.pop();
            }
            s1.push(arr[i]);
        }
    }
}
