public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Coffee Maker");
        products[0].setCategory("Appliances");
        products[0].setPrice(32000.0);

        products[1] = new Product("Desk Lamp", "Lighting", 12500.0);

        products[2] = new Product();
        products[2].setName("Wireless Mouse");
        products[2].setCategory("Electronics");
        products[2].setPrice(9500.0);

        products[3] = new Product("Office Chair", "Furniture", 68000.0);
        products[4] = new Product("Water Bottle", "Accessories", 4200.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}п