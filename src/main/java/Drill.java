public class Drill extends Tool {
    private final int power;

    public Drill(int id, String name, String brand, int dailyRate, boolean available, int power) {
        super(id, name, brand, dailyRate, available);
        if (power <= 0) {
            throw new IllegalArgumentException("Power must be greater than zero.");
        }
        this.power = power;
    }

    @Override
    public void show() {
        printDetails();
        System.out.printf(" | Drill: %d W%n", power);
    }
}
