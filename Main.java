public class Main {
    public static void main(String[] args) {
        Car bmw = new Car.CarBuilder()
                .withBrand("BMW")
                .withModel("X5")
                .withYear(2023)
                .withEngineType("Diesel")
                .isElectric(false)
                .build();

        System.out.println(bmw);
    }
}