import java.util.ArrayList;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

class Product {
    int id;
    String name;
    double price;
    int quantity;

    Product(int i, String n, double p, int q) {
        id = i;
        name = n;
        price = p;
        quantity = q;
    }
}

class Main {
    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();
        
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mariadb://localhost:3306/inventory_db?sslMode=trust";
        String user = "inventory_user";
        String password = System.getenv("DB_PASSWORD");
        Connection con = null;
        try {
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected Successfully!");
        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }

        

        Product p1 = new Product(103, "Mobile", 20000, 50);
        Product p2 = new Product(104, "Refrigerator", 30000, 10);
        Product p3 = new Product(105, "Laptop", 70000, 5);
        Product p4 = new Product(106, "keyboard",2335, 50);
        Product p5 = new Product(107,  "mouse", 500, 45);

        products.add(p1);
        products.add(p2);
        products.add(p3);
        products.add(p4);
        products.add(p5);
        
     //   menu
        
        
      int select = 1;

while (select != 3) {

    System.out.println("1. Add Products");
    System.out.println("2. View Products");
    System.out.println("3. Exit");
    System.out.println("4. search Products");
     System.out.println("5. update Products");
     System.out.println("6. Delete Products");
     System.out.println("7.  search Products by name");
    System.out.println("Enter your choice:");
    select = sc.nextInt();


        
        
        //add new product
        
        if(select==1){
        
System.out.println("Enter Product ID:");
int id = sc.nextInt();
if (id <= 0) {
    System.out.println("Product ID must be greater than zero!");
    continue;
}

      
    boolean duplicate = false;
    try {
        String checkSql = "SELECT id FROM products WHERE id = ?";
        PreparedStatement checkPs = con.prepareStatement(checkSql);
        checkPs.setInt(1, id);
        java.sql.ResultSet checkRs = checkPs.executeQuery();
        if (checkRs.next()) {
            duplicate = true;
        }
    } catch (SQLException e) {
        System.out.println("Database Duplicate Check Failed!");
        e.printStackTrace();
        duplicate = true;
    }
if(duplicate) {
    System.out.println("Product ID already exists!");
}
else {
    // else another code condition

System.out.println("Enter Product Name:");
sc.nextLine();
String name = sc.nextLine();
if (name.trim().isEmpty()) {
    System.out.println("Product Name cannot be empty!");
    continue;
}

System.out.println("Enter Product Price:");
if (!sc.hasNextDouble()) {
    System.out.println("Invalid price! Please enter a number.");
    sc.next();
    continue;
}
double price = sc.nextDouble();

System.out.println("Enter Product Quantity:");
if (!sc.hasNextInt()) {
    System.out.println("Invalid quantity! Please enter a whole number.");
    sc.next();
    continue;
}
int quantity = sc.nextInt();

if (price < 0 || quantity < 0) {
    System.out.println("Price and Quantity cannot be negative!");
    continue;
}

// Create Product Object
Product p0= new Product(id, name, price, quantity);

// Add to ArrayList

try {
    String sql = "INSERT INTO products (id, name, price, quantity) VALUES (?, ?, ?, ?)";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setInt(1, id);
    ps.setString(2, name);
    ps.setDouble(3, price);
    ps.setInt(4, quantity);
    ps.executeUpdate();
    products.add(p0);
    System.out.println("Product Saved in Database!");
    System.out.println("Product Added Successfully!");
} catch (SQLException e) {
    System.out.println("Database Insert Failed!");
    e.printStackTrace();
}

        }
        
        
        }
        //view products
       
     else  if(select==2){

        try {
            String sql = "SELECT * FROM products";
            PreparedStatement ps = con.prepareStatement(sql);
            java.sql.ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");
                System.out.println("ID: " + id);
                System.out.println("NAME: " + name);
                System.out.println("PRICE: " + price);
                System.out.println("QUANTITY: " + quantity);
                if (quantity == 0) {
                    System.out.println("Stock Status: Out of Stock");
                } else {
                    System.out.println("Stock Status: In Stock");
                }
            }
        } catch (SQLException e) {
            System.out.println("Unable to view database products!");
            e.printStackTrace();
        }
    }
    
          //search product
       
    else if (select == 4) {
        System.out.println("Enter Product ID to Search:");
        int searchId = sc.nextInt();
        if (searchId <= 0) {
            System.out.println("Product ID must be greater than zero!");
            continue;
        }
        try {
            String sql = "SELECT * FROM products WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, searchId);
            java.sql.ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("NAME: " + rs.getString("name"));
                System.out.println("PRICE: " + rs.getDouble("price"));
                System.out.println("QUANTITY: " + rs.getInt("quantity"));
            } else {
                System.out.println("Product Not Found!");
            }
        } catch (SQLException e) {
            System.out.println("Database Search Failed!");
            e.printStackTrace();
        }
    }
    
    else if (select == 7) {
        System.out.println("Enter Product Name:");
        sc.nextLine();
        String searchName = sc.nextLine();
        try {
            String sql = "SELECT * FROM products WHERE name = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, searchName);
            java.sql.ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Product Found!");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("NAME: " + rs.getString("name"));
                System.out.println("PRICE: " + rs.getDouble("price"));
                System.out.println("QUANTITY: " + rs.getInt("quantity"));
            } else {
                System.out.println("Product Not Found!");
            }
        } catch (SQLException e) {
            System.out.println("Database Search Failed!");
            e.printStackTrace();
        }
    }
    
    
             //update Product
             
    else if (select == 5) {
        System.out.println("Enter Product ID to Update:");
        int updateId = sc.nextInt();
        if (updateId <= 0) {
            System.out.println("Product ID must be greater than zero!");
            continue;
        }
        System.out.println("Enter New Price:");
        if (!sc.hasNextDouble()) {
            System.out.println("Invalid price! Please enter a number.");
            sc.next();
            continue;
        }
        double price = sc.nextDouble();
        System.out.println("Enter New Quantity:");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid quantity! Please enter a whole number.");
            sc.next();
            continue;
        }
        int quantity = sc.nextInt();

if (price < 0 || quantity < 0) {
    System.out.println("Price and Quantity cannot be negative!");
    continue;
}

        try {
            String sql = "UPDATE products SET price = ?, quantity = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, price);
            ps.setInt(2, quantity);
            ps.setInt(3, updateId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Product Updated Successfully!");
            } else {
                System.out.println("Product Not Found!");
            }
        } catch (SQLException e) {
            System.out.println("Database Update Failed!");
            e.printStackTrace();
        }
    }
                     //Product deleted

    else if (select == 6) {
        System.out.println("Enter Product ID to Delete:");
        int deleteId = sc.nextInt();
        if (deleteId <= 0) {
            System.out.println("Product ID must be greater than zero!");
            continue;
        }
        try {
            String sql = "DELETE FROM products WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, deleteId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Product Deleted Successfully!");
            } else {
                System.out.println("Product Not Found!");
            }
        } catch (SQLException e) {
            System.out.println("Database Delete Failed!");
            e.printStackTrace();
        }
    }

        // invalid choice 

     else if(select != 3){
        System.out.println("invalid number please entered again");
    }
}

        try {
            if (con != null) {
                con.close();
                System.out.println("Database Connection Closed!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("thanku program  exited");
        
    
     }
    }

     
