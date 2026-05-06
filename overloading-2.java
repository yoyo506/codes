public class PowerAbsoluteDemo {

  
    

    static int power(int base, int exponent) {
        return (int) Math.pow(base, exponent);
    }

   
    static double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }


    static float power(float base, float exponent) {
        return (float) Math.pow(base, exponent);
    }


    
    static int absolute(int num) {
        return Math.abs(num);
    }

    static double absolute(double num) {
        return Math.abs(num);
    }

    static float absolute(float num) {
        return Math.abs(num);
    }


    
    public static void main(String[] args) {


        int iBase = 2, iExp = 3;
        int iNum = -10;


        double dBase = 2.5, dExp = 2;
        double dNum = -15.75;

       
        float fBase = 3.0f, fExp = 2.0f;
        float fNum = -7.5f;

        System.out.println("=== Using Overloaded Methods ===");

        System.out.println("Power (int): " + power(iBase, iExp));
        System.out.println("Absolute (int): " + absolute(iNum));

        System.out.println("Power (double): " + power(dBase, dExp));
        System.out.println("Absolute (double): " + absolute(dNum));

        System.out.println("Power (float): " + power(fBase, fExp));
        System.out.println("Absolute (float): " + absolute(fNum));

        System.out.println("\n=== Using Math Class Methods Directly ===");

        System.out.println("Math.pow(int): " + Math.pow(iBase, iExp));
        System.out.println("Math.abs(int): " + Math.abs(iNum));

        System.out.println("Math.pow(double): " + Math.pow(dBase, dExp));
        System.out.println("Math.abs(double): " + Math.abs(dNum));

        System.out.println("Math.pow(float): " + Math.pow(fBase, fExp));
        System.out.println("Math.abs(float): " + Math.abs(fNum));
    }
}