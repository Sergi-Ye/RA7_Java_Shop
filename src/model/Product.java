package model; //ISSUE 10

public class Product {
	private int id;
	private String name;
	private Amount publicPrice; //ISSUE 7 //ISSUE 10
	private Amount wholesalerPrice; //ISSUE 10
	private boolean available;
	private int stock;
	private static int totalProducts;

	static double EXPIRATION_RATE = 0.60;

	public Product(String name, Amount wholesalerPrice, Amount publicPrice, boolean available, int stock) { //ISSUE 7
		super();
		this.id = totalProducts + 1;
		this.name = name;
		this.wholesalerPrice = wholesalerPrice;
                this.publicPrice = publicPrice; //ISSUE 7
		this.available = available;
		this.stock = stock;
		totalProducts++;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Amount getPublicPrice() {
		return publicPrice;
	}

	public void setPublicPrice(Amount publicPrice) {
		this.publicPrice = publicPrice;
	}

	public Amount getWholesalerPrice() {
		return wholesalerPrice;
	}

	public void setWholesalerPrice(Amount wholesalerPrice) {
		this.wholesalerPrice = wholesalerPrice;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public static int getTotalProducts() {
		return totalProducts;
	}

	public static void setTotalProducts(int totalProducts) {
		Product.totalProducts = totalProducts;
	}

	public void expire() { //ISSUE 10
		EXPIRATION_RATE = 0.2;
		this.publicPrice = new Amount(this.publicPrice.getValue() * EXPIRATION_RATE);
	}

    @Override
    public String toString() { //ISSUE 10
        return "Product{" + "id=" + id + ", name=" + name + 
        ", publicPrice=" + publicPrice.toString()+ 
        ", wholesalerPrice=" + wholesalerPrice.toString()+ 
        ", available=" + available + ", stock=" + stock + '}';
    }
        
        
}