class Mobile extends Product {
    private String ram;
    private String gpu;
    private int port;

    public Mobile() {
        super();
        this.ram = "";
        this.gpu = "";
        this.port = 0;
    }

    public Mobile(int id, String name, double size, double price, int quantity,
                  String ram, String gpu, int port) {
        super(id, name, size, price, quantity);
        this.ram = ram;
        this.gpu = gpu;
        this.port = port;
    }

    public String getRam() {
        return ram;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public String getGpu() {
        return gpu;
    }

    public void setGpu(String gpu) {
        this.gpu = gpu;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    //@Override
    public double getTotalPrice() {
        double basePrice = getPrice() * getQuantity();
        double multiplier = 1.0;

        if (ram.equals("4G")) {
            if (getSize() < 5) {
                multiplier = 1.0;
            } else {
                multiplier = 1.3;
            }
        } else if (ram.equals("8G")) {
            if (getSize() < 5) {
                multiplier = 1.2;
            } else {
                multiplier = 1.5;
            }
        }

        return basePrice * multiplier;
    }

    @Override
    public String toString() {
        return super.toString() + String.format("| %-10s| %-20s| %-10d| %-20.0f",
                ram, gpu, port, getTotalPrice());
    }
}