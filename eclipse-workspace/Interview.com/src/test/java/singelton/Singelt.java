package singelton;

public class Singelt {

	public static void main(String[] args) {
		// get instance
        Printer p = Printer.getInstance();
      

        // print instance reference
        System.out.println(p);
        

	}

}
class Printer {
    // static instance
    private static Printer p =null ;

    // private constructor to prevent instantiation
    private Printer() {
    }

    // method to get the single instance
    public static Printer getInstance() {
        if (p == null) {
            p = new Printer();
        }
        return p;
    }
}

