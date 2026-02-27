public class ScopeVariab {

    public static void main(String[] args) {

        int x = 10;  // local variable inside main

        if (x > 5) {
            int y = 20;  // local to this if-block
            System.out.println(x); // ✅ Works
            System.out.println(y); // ✅ Works
        }

        System.out.println(x); // ✅ Works
        System.out.println(y); // ❌ ERROR - y does not exist here
    }
} 
  

