public class StaticMethodElectricityBill {

    static double calculateBill(double units) {

        double bill;

        if (units <= 100) {
            bill = units * 2;
        }
        else if (units <= 200) {
            bill = (100 * 2) + ((units - 100) * 3);
        }
        else {
            bill = (100 * 2) + (100 * 3) + ((units - 200) * 5);
        }

        return bill;
    }

    public static void main(String[] args) {

        double units = 250;

        double result = StaticMethodElectricityBill.calculateBill(units);

        System.out.println("Electricity Bill = " + result);
    }
}