package main;

import model.Product;
import model.Sale;
import model.Amount; //ISSUE 10
import java.util.Scanner;
import java.util.ArrayList;

public class Shop {

    private Amount cash; //ISSUE  10
    private ArrayList<Product> inventory = new ArrayList<>();
    private ArrayList<Sale> sales = new ArrayList<>();

    final static double TAX_RATE = 1.04;

    static Scanner scanner = new Scanner(System.in);
    
    public Shop() {        
        cash = new Amount(100.00); //ISSUE 10
    }

    public static void main(String[] args) {
        Shop shop = new Shop();

        shop.loadInventory();

        initSession();
        int opcion = 0;
        boolean exit = false;

        do {
            System.out.println("\n");
            System.out.println("===========================");
            System.out.println("Menu principal miTienda.com");
            System.out.println("===========================");
            System.out.println("1) Contar caja");
            System.out.println("2) A\u00f1adir producto");
            System.out.println("3) A\u00f1adir stock");
            System.out.println("4) Marcar producto proxima caducidad");
            System.out.println("5) Ver inventario");
            System.out.println("6) Venta");
            System.out.println("7) Ver ventas");
            System.out.println("8) Ver total de ventas"); //ISSUE 9
            System.out.println("9) Borrar un producto del inventario");
            System.out.println("10) Salir programa");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    shop.showCash();
                    break;

                case 2:
                    shop.addProduct();
                    break;

                case 3:
                    shop.addStock();
                    break;

                case 4:
                    shop.setExpired();
                    break;

                case 5:
                    shop.showInventory();
                    break;

                case 6:
                    shop.sale();
                    break;

                case 7:
                    shop.showSales();
                    break;
                    
                //ISSUE 9
                case 8:
                    shop.totalSales(); 
                    break;
                //ISSUE 9
                case 9:
                    shop.deleteProduct();
                    break;
                case 10: //ISSUE 4
                    exit = true;
                    break;
            }
        } while (!exit);
    }
    
    
    public static void initSession(){
        
        boolean correcto = false;
        do{
            System.out.println("Introduce el numero de Empleado:");
            int employeeId = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Introduce la Contrasena:");
            String password = scanner.nextLine();

            model.Employee empleado = new model.Employee("test", employeeId, password);
            
            if(empleado.login(empleado.getEmployeeld(), empleado.getPassword())){
                System.out.println("Login correcto");
                correcto = true;
            }else{
                System.out.println("Nombre o contraseña incorrectos\n");
            }
        }while(correcto == false);
    }
    

    /**
     * load initial inventory to shop
     */
    public void loadInventory() { //ISSUE 7 //ISSUE 10
        addProduct(new Product("MANZANA", new Amount(10.00), new Amount(15.00), true, 10)); 
        addProduct(new Product("PERA", new Amount(20.00), new Amount(25.00), true, 20));
        addProduct(new Product("HAMBURGUESA", new Amount(30.00), new Amount(35.00), true, 30));
        addProduct(new Product("FRESA", new Amount(5.00), new Amount(10.00), true, 20));
    }

    /**
     * show current total cash
     */
    private void showCash() {
        System.out.println("Dinero actual: " + cash.toString()); //ISSUE 10
    }

    /**
     * add a new product to inventory getting data from console
     */
    public void addProduct() {
        if (isInventoryFull()) {
            System.out.println("No se pueden a\u00f1adir mas productos");
            return;
        }
        scanner.nextLine();
        System.out.print("Nombre: ");
        String name = scanner.nextLine().toUpperCase();
        //ISSUE3
        Product product = findProduct(name);
        
        if(product != null){
            System.out.println("Este producto ya existe!");
            return;
        }
        //ISSUE3
        System.out.print("Precio mayorista: ");
        double wholesalerPrice = scanner.nextDouble();
        //ISSUE 7
        System.out.print("Precio publico: ");
        double publicPrice = scanner.nextDouble();
        //ISSUE 7
        
        System.out.print("Stock: ");
        int stock = scanner.nextInt();

        addProduct(new Product(name, new Amount(wholesalerPrice), new Amount(publicPrice), true, stock)); //ISSUE 7 //ISSUE 10
        System.out.println(name + " anadido con exito");
    }

    /**
     * add stock for a specific product
     */
    public void addStock() {
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next().toUpperCase();
        Product product = findProduct(name);

        if (product != null) {
            // ask for stock
            System.out.print("Seleccione la cantidad a a\u00f1adir: ");
            int stock = scanner.nextInt();
            // update stock product
            product.setStock(stock + product.getStock()); //ISSUE 5
            System.out.println("El stock del producto " + name + " ha sido actualizado a " + product.getStock());

        } else {
            System.out.println("No se ha encontrado el producto con nombre " + name);
        }
    }

    /**
     * set a product as expired
     */
    private void setExpired() {
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next().toUpperCase();

        Product product = findProduct(name);

        if (product != null) {
            //ISSUE 8
            double precioDescuento = product.getPublicPrice().getValue() * 0.6; //ISSUE 10
            product.getPublicPrice().setValue(precioDescuento); //ISSUE 10
            
            System.out.println("El precio del producto " + name + " ha sido actualizado a " + precioDescuento + product.getPublicPrice().getCurrency()); //ISSUE 10
            //ISSUE 8
            
        }
    }

    /**
     * show all inventory
     */
    public void showInventory() {
        System.out.println("Contenido actual de la tienda:");
        for (Product product : inventory) {
            if (product != null) {
                System.out.println(product.toString()); //ISSUE 2
            }
        }
    }

    /**
     * make a sale of products to a client
     */
    public void sale() {
        // ask for client name
        Scanner sc = new Scanner(System.in);
        System.out.println("Realizar venta, escribir nombre cliente");
        String nombreCliente = sc.nextLine();
        
        model.Client client = new model.Client(nombreCliente);
        
        ArrayList<Product> productos = new ArrayList<>();
        
        // sale product until input name is not 0
        double totalAmount = 0.0;
        String name = "";
        while (!name.equals("0")) {
            System.out.println("Introduce el nombre del producto, escribir 0 para terminar:");
            name = sc.nextLine().toUpperCase();
            if (name.equals("0")) {
                break;
            }
            Product product = findProduct(name);
            boolean productAvailable = false;

            if (product != null && product.isAvailable()) {
                productAvailable = true;
                totalAmount += product.getPublicPrice().getValue();
                product.setStock(product.getStock() - 1);
                // if no more stock, set as not available to sale
                if (product.getStock() == 0) {
                    product.setAvailable(false);
                }
                productos.add(product);
                
                System.out.println("Producto a\u00f1adido con Exito");
            }

            if (!productAvailable) {
                System.out.println("Producto no encontrado o sin stock");
            }
        }

        // show cost total
        totalAmount = totalAmount * TAX_RATE;
        Amount total = new Amount(totalAmount);
        
        cash.setValue(cash.getValue()+ totalAmount); //ISSUE 10
        System.out.println("Venta realizada con exito, total: " + total.toString());
        
        double balanceFinal = client.getBalance().getValue() - total.getValue();
        client.getBalance().setValue(balanceFinal);
        
        if(!client.pay(total)){
            System.out.println("Cantidad a deber: " + client.getBalance().toString());
        }
        
        System.out.println("SALDO RESTANTE DE LA CUENTA: " + client.getBalance().toString());
        addSale(new Sale(client, productos, total)); //ISSUE 6
        
    }
    
    /**
     * show all sales
     */
    public void showSales() {
        System.out.println("Lista de ventas:");
        for (Sale sale : sales) {
            if (sale != null) {
                //ISSUE 6
                System.out.println("--------------------------------------");
                System.out.println("Cliente: " + sale.getClient().getName().toUpperCase());
                System.out.print("Productos: ");
                for(Product product: sale.getProducts()){
                    if(product != null){
                        System.out.print(product.getName() + ", ");
                    }
                }
                System.out.println("\nTotal: " + sale.getAmount().toString()); //ISSUE 10
                System.out.println("--------------------------------------");
                //ISSUE 6
            }
        }
    }
    
    //ISSUE 9
    public void totalSales(){
        int total = sales.size();
        
        System.out.println("Ventas totales: "+ total);
    }
    //ISSUE 9
    
    public void deleteProduct(){
        System.out.println("\nIntroduce el nombre del producto:");
        scanner.nextLine();
        String nombre = scanner.nextLine().toUpperCase();
        
        Product product = findProduct(nombre);
        if(product == null){
            System.out.println("Este producto no existe en el inventario"); 
            return;
        }
        
        inventory.remove(product);
        System.out.println("El producto: " + product.getName() + ", se ha eliminado correctamente");
    }

    /**
     * add a product to inventory
     *
     * @param product
     */
    public void addProduct(Product product) {
        if (isInventoryFull()) {
            System.out.println("No se pueden a\u00f1adir mas productos, se ha alcanzado el maximo de " + inventory.size());
            return;
        }
        
        inventory.add(product);
    }
    
    //ISSUE 6
    public void addSale(Sale sale) {
        sales.add(sale);
        
    }
    //ISSUE 6

    /**
     * check if inventory is full or not
     *
     * @return true if inventory is full
     */
    public boolean isInventoryFull() {
        if (inventory.size() == 1000) {
            return true;
        } else {
            return false;
        }
    }
    
    /**
     * find product by name
     *
     * @param name
     * @return product found by name
     */
    public Product findProduct(String name) {
        for(Product product: inventory){
            if(!inventory.isEmpty() && product.getName().equals(name)){
                return product;
            }  
        }
        return null;        
    } 

}
