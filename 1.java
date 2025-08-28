// Write a program to implement stack using arrays.
class Stack {
        int top = -1 ;
        int maxSize = 100 ;
        int[] stack = new int[maxSize] ;

        void push(int x) {
            if (top >= maxSize - 1) {
                System.out.println("Stack Overflow");
            }
            else {
                stack[++top] = x ;
            }
        }

        void pop() {
            if (top < 0) {
                System.out.println("Stack Underflow") ; 
                return -1 ;
            }
            return stack[top--] ;
        }

        void display () {
            for (int i = top ; i >= 0 ; i--){
                System.out.println(stack[i]);
            }
        }

        public static void main(String[] args) {
            Stack s = new Stack() ;
            s.push(10);
            s.push(20);
            s.push(30);
            s.display();
            System.out.println("Popped: " + s.pop());
            s.display();
        }
}