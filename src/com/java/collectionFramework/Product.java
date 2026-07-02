package com.java.collectionFramework;

import java.util.Objects;

public class Product {

	private int prodId;
	private String prodName;
	private float proQuantity;
	
	public Product()
	{
		
	}
	
	
	public Product(int prodId, String prodName, float proQuantity) {
		super();
		this.prodId = prodId;
		this.prodName = prodName;
		this.proQuantity = proQuantity;
	}


	@Override
	public int hashCode() {
		return Objects.hash(proQuantity, prodId, prodName);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Float.floatToIntBits(proQuantity) == Float.floatToIntBits(other.proQuantity) && prodId == other.prodId
				&& Objects.equals(prodName, other.prodName);
	}

	@Override
	public String toString() {
		return "Product [prodId=" + prodId + ", prodName=" + prodName + ", proQuantity=" + proQuantity + "]";
	}
	
	

}
