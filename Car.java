public class Car {
    private final String brand;
    private final String model;
    private final int year;
    private final String engineType;
    private final boolean isElectric;

    private Car(CarBuilder builder) {
        this.brand = builder.brand;
        this.model = builder.model;
        this.year = builder.year;
        this.engineType = builder.engineType;
        this.isElectric = builder.isElectric;
    }

    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public String getEngineType() { return engineType; }
    public boolean isElectric() { return isElectric; }

    @Override
    public String toString() {
        return brand + " " + model + " (" + year + ") - " +
                engineType + (isElectric ? " [Electric]" : "");
    }

    // Builder Class
    public static class CarBuilder {
        private String brand;
        private String model;
        private int year;
        private String engineType;
        private boolean isElectric;

        public CarBuilder withBrand(String brand) {
            this.brand = brand;
            return this;
        }

        public CarBuilder withModel(String model) {
            this.model = model;
            return this;
        }

        public CarBuilder withYear(int year) {
            this.year = year;
            return this;
        }

        public CarBuilder withEngineType(String engineType) {
            this.engineType = engineType;
            return this;
        }

        public CarBuilder isElectric(boolean isElectric) {
            this.isElectric = isElectric;
            return this;
        }

        public Car build() {
            validate();
            return new Car(this);
        }

        private void validate() {
            if (brand == null || model == null) {
                throw new IllegalArgumentException("Brand and Model are required fields.");
            }
        }
    }
}