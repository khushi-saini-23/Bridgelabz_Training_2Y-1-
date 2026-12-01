package Stack;

public class StackOp {

        int arr[]=new int[5];
        int top=0;
        //Push
        public void push(int data){
            arr[top]=data;
            top++;
        }
        // POP
        public void pop(){
            top--;
        }
        //Peek
        public void peek(){
        System.out.println(arr[top-1]);
        }
        // isEmpty
        public boolean isEmpty() {
            return top == 0;
        }

        //Display
        public void display(){
            for(int n:arr){
                System.out.print(n+" ");
            }
        }
    }
