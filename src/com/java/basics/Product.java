package com.java.basics;

public class Product {
		int productId;
		public int getProductId() {
			return productId;
		}
		public void setProductId(int productId) {
			this.productId = productId;
		}
		public int getProductQuantity() {
			return productQuantity;
		}
		public void setProductQuantity(int productQuantity) {
			this.productQuantity = productQuantity;
		}
		public int getProductPrice() {
			return productPrice;
		}
		public void setProductPrice(int productPrice) {
			this.productPrice = productPrice;
		}
		int productQuantity;
		int productPrice;
		
		public void calculateTotal()
		{
			int total=productQuantity*productPrice;
			System.out.println("Total is : "+total);
		}
		
		public static void main(String args[])
		{
			Product p=new Product();
			
			p.setProductId(101);
			p.setProductQuantity(5);
			p.setProductPrice(300);
			p.calculateTotal();
			
		}
}
