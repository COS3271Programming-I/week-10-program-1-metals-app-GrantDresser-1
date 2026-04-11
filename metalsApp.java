// metalsApp
// Grant Dresser
// 4/10/2026

import java.util.Scanner;

public class metalsApp {

    // method to convert temps from celsius to fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many metals do you want to enter? ");
        int count = input.nextInt();
        input.nextLine(); // clear buffer

        // arrays to store data
        String[] names = new String[count];
        double[] densities = new double[count];
        double[] meltsF = new double[count];
        double[] boilsF = new double[count];
        int[] hardnesses = new int[count];

        // iinput loop
        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter data for metal #" + (i + 1));

            System.out.print("Name: ");
            names[i] = input.nextLine();

            System.out.print("Density (g/cm^3): ");
            densities[i] = input.nextDouble();

            System.out.print("Melting Point (C): ");
            double meltC = input.nextDouble();

            System.out.print("Boiling Point (C): ");
            double boilC = input.nextDouble();

            System.out.print("Hardness (0-10): ");
            hardnesses[i] = input.nextInt();
            input.nextLine(); 

            // convert temps to fahrenheit
            meltsF[i] = celsiusToFahrenheit(meltC);
            boilsF[i] = celsiusToFahrenheit(boilC);
        }

        // output table
        System.out.println("\n--- Metals Table ---");
        System.out.printf("%-10s %-10s %-12s %-12s %-10s\n",
                "Name", "Density", "Melt (F)", "Boil (F)", "Hardness");

        for (int i = 0; i < count; i++) {
            System.out.printf("%-10s %-10.2f %-12.2f %-12.2f %-10d\n",
                    names[i], densities[i], meltsF[i], boilsF[i], hardnesses[i]);
        }

        input.close();
    }
}