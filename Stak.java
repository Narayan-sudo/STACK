//AYUSH NARAYAN OJHA

public class Stak {
    static class Stok{
        static int max=10;
        static int arr[]=new int[max];
        static int idx=-1;
        static int size;

        public static void push(int n) {
            if(idx==max-1) {
                System.out.println("the stack is full");
                return;
            }
            idx++;
            arr[idx]=n;
            size++;
        }

        public static void pop() {
            if(idx==-1) {
                System.out.println("the stack is vacant");
                return;
            }
            System.out.println("your data deleted was :- "+arr[idx]);
            arr[idx]=0;
            idx--;
            size--;

        } 
        public static void peek() {
            if(idx==-1) {
                System.out.println("the statck is empty");
                return;
            }
            System.out.println("your data is : "+arr[idx]);

        }
        
        public static void traverse() {
            int y=0;
            while(y<=idx) {
                System.out.print(arr[y]+" ");
                y++;
            }
        }
       
    }
    public static void main(String args[]) {
        Stok s=new Stok();
       s.push(12);
       s.push(13);
       s.push(78);
       s.push(23);
       s.peek();
       s.traverse();
       System.out.println(Stok.size);
    }
}