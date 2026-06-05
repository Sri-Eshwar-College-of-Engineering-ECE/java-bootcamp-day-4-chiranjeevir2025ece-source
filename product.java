class Product {
    int productId;
    String productName;

    static int totalProducts = 0;

    Product(int productId, String productName) {
        this.productId = productId;
        this.productName = productName;
        totalProducts++;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
    }

    public static void main(String[] args) {
        Product p1 = new Product(1, "Laptop");
        Product p2 = new Product(2, "Mobile");
        Product p3 = new Product(3, "Headphones");

        p1.display();
        p2.display();
        p3.display();

        System.out.println("Total Products Created: " + totalProducts);
    }
}