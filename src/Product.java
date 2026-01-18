// Câu 1: Lớp trừu tượng Product
abstract class Product {
    private int id;
    private String name;
    private double size;
    private double price;
    private int quantity;

    public Product() {
        this.id = 0;
        this.name = "";
        this.size = 0.0;
        this.price = 0.0;
        this.quantity = 0;
    }

    public Product(int id, String name, double size, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.size = size;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public abstract double getTotalPrice();

    @Override
    public String toString() {
        return String.format("%-10d| %-20s| %-10.1f| %-15.0f| %-10d",
                id, name, size, price, quantity);
    }
}
