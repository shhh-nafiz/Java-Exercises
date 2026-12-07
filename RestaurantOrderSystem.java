class Restaurant {
    protected double foodPrice;
    protected double taxRate = 10.0;

    public Restaurant(double foodPrice) {
        this.foodPrice = foodPrice;
    }

    public double calculateTotalBill() {
        double tax = foodPrice * taxRate / 100;
        return foodPrice + tax;
    }

    public int estimateDeliveryTime() {
        return 40;
    }

    public void displayBill() {
        System.out.println("Food Price: " + foodPrice);
        System.out.println("Tax Rate: " + taxRate + "%");
        System.out.println("Total Bill: " + calculateTotalBill());
        System.out.println("Delivery Time: " + estimateDeliveryTime() + " minutes");
    }
}

class FastFoodRestaurant extends Restaurant {

    public FastFoodRestaurant(double foodPrice) {
        super(foodPrice);
        taxRate = 15.0;
    }

    @Override
    public int estimateDeliveryTime() {
        return 20;
    }
}

class FineDiningRestaurant extends Restaurant {

    public FineDiningRestaurant(double foodPrice) {
        super(foodPrice);
    }

    @Override
    public int estimateDeliveryTime() {
        return 60;
    }
}

public class RestaurantOrderSystem {
    public static void main(String[] args) {

        Restaurant r1 = new Restaurant(1000);
        Restaurant r2 = new FastFoodRestaurant(1000);
        Restaurant r3 = new FineDiningRestaurant(1000);

        System.out.println("General Restaurant");
        r1.displayBill();

        System.out.println("\nFast Food Restaurant");
        r2.displayBill();

        System.out.println("\nFine Dining Restaurant");
        r3.displayBill();
    }
}
