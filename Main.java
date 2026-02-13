public class Main {

    public static void main(String[] args)
    {
        // Declarations
        double yearlyCost;
        double springCost;
        double summerCost;
        double fallCost;
        double winterCost;


        // Prompt the user for data entry
        System.out.println("Enter the maintenance cost for spring: ");

        // Simulate user input
        System.out.println("The cost for spring is 110. ");
        springCost = 110;

        //Prompt the user for data entry
        System.out.println("Enter the maintenance cost for summer: ");

        // Simulate user input
        System.out.println("The cost for summer is 103. ");
        summerCost = 103;

        // Prompt the user for data entry
        System.out.println("Enter the maintenance cost for fall: ");

        // Simulate user input
        System.out.println("The cost for fall is 78. ");
        fallCost = 78;

        // Prompt the user for data entry
        System.out.println("Enter the maintenance cost for winter: ");

        // Simulate user input
        System.out.println("The cost for winter is 118. ");
        winterCost = 118;

        // Calculate and display the yearly cost
        yearlyCost = springCost + summerCost + fallCost + winterCost;
        System.out.println("After adding all four seasons, your yearly maintenance cost is " + yearlyCost + ".");





    }
}