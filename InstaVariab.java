public class InstaVariab {

    // Instance variable
    String name;
    final double MAX_SOLD = 500;

    public void setName(String n) {
        name = n;  // Accessing instance variable
    }

   

    public void printName() {
        System.out.println(name);
    }

    public void printMax() {
        System.out.println(MAX_SOLD);
    }

    public static void main(String[] args) {
        InstaVariab p1 = new InstaVariab();
        InstaVariab p2 = new InstaVariab();

        p1.setName("Alice");
        p2.setName("Bob");

        p1.printName(); // Outputs: Alice
        p2.printName(); // Outputs: Bob

        p1.printMax(); 
      
    }
}
