package application;

import java.util.Scanner;

import entities.Product;

public class Program {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 
		 
		 Product product = new Product();
		 System.out.println("Enter Product info:");
		 System.out.println("TV:");
		 product.name = sc.nextLine();
		 System.out.println("prince:");
		 product.price = sc.nextDouble();
		 System.out.println("quantity:");
		 product.quantity = sc.nextInt();
		 System.out.println(product);
		 
		 System.out.println(" quantidades de produtos a serem adicionados:");
		 int quantity = sc.nextInt();	
		 product.AddQuantity(quantity);
		 System.out.println(product);
		 
		 
		 System.out.println(" quantidades de produtos a serem removidos:");
		 int remocao = sc.nextInt();	
		 product.RemoveQuantity(remocao);
		 System.out.println(product);
		 
	
		 
sc.close();
	}

}
