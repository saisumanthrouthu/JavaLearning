package com.nit.blc.day2;

public class ProductClass 
{
	 int productId;
	 String productName;
	 double productPrice;
	
	
	public void setProductInformation(int id,String name,double price)
	{
		productId=id;
		productName=name;
		productPrice=price;
	}


	@Override
	public String toString() {
		return "ProductClass [productId=" + productId + ", productName=" + productName + ", productPrice="
				+ productPrice + "]";
	}
		
		
		
		
		
		
}

