public abstract class Tool {
    private final int id;
    private String name;
    private String brand;
    private int dailyRate;
    private boolean available;

    protected Tool(int id, String name, String brand, int dailyRate, boolean available) {
        this.id = id;
        this.available = available;
        updateDetails(name, brand, dailyRate);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public int getDailyRate() {
        return dailyRate;
    }

    public final void updateDetails(String name, String brand, int dailyRate) {
        if (name.isBlank() || brand.isBlank()) {
            throw new IllegalArgumentException("Name and brand cannot be empty.");
        }
        if (dailyRate <= 0) {
            throw new IllegalArgumentException("Daily rate must be greater than zero.");
        }
        this.name = name;
        this.brand = brand;
        this.dailyRate = dailyRate;
    }

    public void rentOut() {
        if (!available) {
            throw new IllegalArgumentException("This tool is already rented out.");
        }
        available = false;
    }

    public void returnTool() {
        if (available) {
            throw new IllegalArgumentException("This tool is already available.");
        }
        available = true;
    }

    protected void printDetails() {
        System.out.printf("#%d %s (%s) | %d SEK/day | %s",
                id, name, brand, dailyRate, available ? "Available" : "Rented out");
    }

    public abstract void show();
}
