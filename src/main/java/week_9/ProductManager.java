package week_9;

import java.util.List;

import static input.InputUtils.*;

class ProductManager {
    
    ProductDB database; //object to access instance methods in the ProductDB class
    
    private final String menu = "" +
            "1. Show all products\n" +
            "2. Add a product\n" +
            "3. Edit a product's quantity\n" +
            "4. Delete a product\n" +
            "9. Quit";


    public static void main(String[] args) {
        // You do not need to modify this method.
        ProductManager productManager = new ProductManager();
        productManager.start();
    }
    
    
    public void start() {
        // You do not need to modify this method.
        database = new ProductDB();
        showMenuDoAction();
    }
    
    
    private void showMenuDoAction() {
        // You do not need to modify this method.
        
        int choice;
        
        while (true) {

            System.out.println(menu);
            choice = intInput("Enter choice");

            if (choice == 1) {
                showAll();
            } else if (choice == 2) {
                addProduct();
            } else if (choice == 3) {
                editProductQuantity();
            } else if (choice == 4) {
                deleteProduct();
            } else if (choice == 9) {
                break;   // end the loop
            } else {
                System.out.println("Invalid choice, please try again");
            }
        }
    }
    
    
    protected void showAll() {

        // call method in ProductDB to fetch all products, sorted by product name.
        List<Product> listOfProducts = database.fetchAll();

        if (listOfProducts == null) {
            System.out.println("No products found");
        } else {
            for (Product product : listOfProducts) {
                System.out.println(product);
            }
        }

    }
    
    protected void addProduct() {

        // ask user for product name and quantity. Use intInput, not positiveIntInput.
        String newProductName = stringInput("Enter product name you want to add");
        int newProductQuantity = intInput("Enter product quantity");

        // call method in ProductDB to add this product
        Product newProduct = new Product(newProductName, newProductQuantity);
        boolean wasProductAdded = database.addProductDB(newProduct);

        if (wasProductAdded) {
            System.out.println("Product added");

            //  If a product with this name is already in the database,
            //  display this exact message: "Product already in database"
        } else {
            System.out.println("Product already in database");
        }

    }
    
    protected void editProductQuantity() {

        // ask user for the name of the product to edit, and the new quantity.
        //  Use intInput, not positiveIntInput.
        String updateProductName = stringInput("Enter product name you want to edit");
        int updateProductQuantity = intInput("Enter new product quantity");

        // call method in ProductDB to edit this product's quantity.
        Product updateProduct = new Product(updateProductName, updateProductQuantity);
        boolean wasProductAdded = database.editProductQuantity(updateProduct);

        //  Display confirmation message if product found and quantity edited.
        if (wasProductAdded) {
            System.out.println("Product quantity was edited");
        } else {

            // If a product with the name given does not exist,
            //  do not make any changes to the database, and display
            //  this exact message: "Product to edit not found"
            System.out.println("Product to edit not found"); //todo fix?
        }

    }
    
    protected void deleteProduct() {

        System.out.println("Products you can delete: ");

        List<Product> listOfProducts = database.fetchAll();
        for (Product product : listOfProducts) {
            System.out.println(product);
        }

        // ask user for the name of a product to delete.
        String deleteProductName = stringInput("Enter product name you want to delete");

        // call method in ProductDB to delete this product's record from the database.
        boolean isDeleted = database.deleteProduct(deleteProductName);

        //  Display a confirmation message.
        if (isDeleted) {
            System.out.println("Product deleted");

            // If a product with the name given does not exist,
            //  do not make any changes to the database, and display
            //  this exact message: "Product to delete not found"
        } else {
            System.out.println("Product to delete not found"); //todo fix?
        }

    }
    
}