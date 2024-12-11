package week_9;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Talk to your database from here.

 Use the db_url variable in DBConfig to create your database connection
 This is necessary so the tests can replace your database with a test database.

 You can access this variable with

 DBConfig.db_url

*/

public class ProductDB {

    // return type is list,confirmed
    public List<Product> fetchAll() {

        // get all products from the database.

        String connectionUrl = DBConfig.db_url;

        List<Product> products = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(connectionUrl);
             Statement getAllProductsStatement = connection.createStatement()) {

            ResultSet resultSet = getAllProductsStatement.executeQuery("SELECT * FROM inventory ORDER BY name");

            // loop over result set, get each row, get the data from that row, make
            // a Product object, add to the list.
            while (resultSet.next()) {
                String name = resultSet.getString("name");
                int quantity = resultSet.getInt("quantity");
                Product product = new Product(name, quantity);
                products.add(product);
            }
            return products;

        } catch (SQLException e) {
            System.out.println("Error fetching all data");
            //e.printStackTrace();
            return null;    // to indicate no data available
        }

    }

    // don't print messages to the user from anywhere in this file.
    // this file is only used to talk to the database

    public boolean addProductDB(Product product) {

        // SQL INSERT STATEMENT
        String insertProductSQL = "INSERT INTO inventory (name, quantity) VALUES (?, ?)";

        try (Connection connection = DriverManager.getConnection(DBConfig.db_url);
        PreparedStatement preparedStatement = connection.prepareStatement(insertProductSQL))
        {
            preparedStatement.setString(1, product.getName());
            preparedStatement.setInt(2, product.getQuantity());
            preparedStatement.executeUpdate();

            // we get here if the product is successfully added (it's not a duplicate name)
            // return true if product was successfully added
            return true;

        } catch ( SQLException e ) {

            // we get here if there's an error, product is not added
            // we can do something here to ProductManager that the product was NOT added
            System.out.println("Error adding new product " + product);
            //e.printStackTrace();

            return false;
        }

    }

    public boolean editProductQuantity(Product product) {

        // SQL SET (UPDATE) STATEMENT
        String updateProductQuantitySQL = "UPDATE inventory SET quantity = ? WHERE name = ?";

        try (Connection connection = DriverManager.getConnection(DBConfig.db_url);
        PreparedStatement preparedStatement = connection.prepareStatement(updateProductQuantitySQL)){

            preparedStatement.setInt(1, product.getQuantity());
            preparedStatement.setString(2, product.getName());
            /*executeUpdate() will return the row count (1 or more) if a row changed,
            * or it will return 0 if nothing changed. Storing that value into int variable
            * so it can be used in if statement*/
            int executed = preparedStatement.executeUpdate();

            // return true if SQL Update executes
            if (executed >= 1) {
                return true;
            } else {
                return false;
            }



        } catch (SQLException e) {
//            System.out.println("Error updating product " + product);
//            e.printStackTrace();

            // return false if SQL Update does not execute, does not update database
            return false;
        }

    }

    public boolean deleteProduct(String productName) {

        String deleteProductSQL = "DELETE FROM inventory WHERE name = ?";

        try ( Connection connection = DriverManager.getConnection(DBConfig.db_url);
        PreparedStatement preparedStatement = connection.prepareStatement(deleteProductSQL)) {

            preparedStatement.setString(1, productName);
            /*executeUpdate() will return the row count (1 or more) if a row changed,
             * or it will return 0 if nothing changed. Storing that value into int variable
             * so it can be used in if statement*/
            int executed = preparedStatement.executeUpdate();

            // return true if SQL Delete executes
            if (executed >= 1) {
                return true;
            } else {
                return false;
            }

        } catch (SQLException e) {
            //System.out.println("Product to delete not found");
            //e.printStackTrace();
            return false;
        }
    }
}
