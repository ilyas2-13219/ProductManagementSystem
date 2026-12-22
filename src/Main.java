public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        // Product 1: no-argument constructor + setters
        products[0] = new Product();
        products[0].setName("Laptop");
        products[0].setCategory("Electronics");
        products[0].setPrice(750000.0);

        // Product 2: parameterized constructor
        products[1] = new Product("Mouse", "Accessories", 8500.0);

        // Product 3: no-argument constructor + setters
        products[2] = new Product();
        products[2].setName("Notebook");
        products[2].setCategory("Stationery");
        products[2].setPrice(1200.0);

        // Product 4: parameterized constructor
        products[3] = new Product("Headphones", "Electronics", 25000.0);

        // Product 5: parameterized constructor
        products[4] = new Product("Backpack", "Accessories", 18000.0);

        // Display all products
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}
