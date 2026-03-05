package entities;

public class Product {
	public String name;
	public Double price;
	public int quantity;
	
	public double TotalValueInStock() {
		return price * quantity;
	}
	
	public int AddQuantity(int quantity) {
		 this.quantity =+ quantity;
		 return quantity;
	}
	
	public int RemoveQuantity(int remocao) {
		this.quantity =- quantity;
		return quantity;
	}
	
	 public String toString() {
		 
		return name + " " + price +" " +  quantity + " " + TotalValueInStock(); 
	 }
}
