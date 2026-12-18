public class Ladder extends Tool {
    private final int height;

    public Ladder(int id, String name, String brand, int dailyRate, boolean available, int height) {
        super(id, name, brand, dailyRate, available);
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be greater than zero.");
        }
        this.height = height;
    }

    @Override
    public void show() {
        printDetails();
        System.out.printf(" | Ladder: %d cm%n", height);
    }
}
