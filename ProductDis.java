//Q.2
//Product Discount System
//Class Product with:
//
//Private fields: id, name, price
//
//Method getDiscountedPrice()
//
//Logic:
//
//5000 → 20% discount
//
//2000 → 10%
//
//else → no discount
//
//Task:
//
//Create an array of 5 products.
//
//Print name, original price, and discounted price.

package Prod.dis;
import java.util.*;
class Product
{
	private int id;
	private String name;
	private double price;
	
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
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
}

class Dis
{
	public void DiscountPrice(Product[] p)
	{
		double discount=0;
		for(int i=0;i<p.length;i++)
		{
			if(p[i].getPrice() > 5000)
			{
				discount=p[i].getPrice()*0.20;
			}
			else if(p[i].getPrice()>2000)
			{
				discount=p[i].getPrice()*0.10;
			}
			else
			{
				discount = 0;
			}
	     double finalPrice=p[i].getPrice()-discount;
	     System.out.println(" id is :"+p[i].getId() + "    " +"name is :"+p[i].getName()+"    "+"price is :"+p[i].getPrice()+"   "+"discounted price is :"+finalPrice);
	
	    }
	}
}
public class ProductDis {

	public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 Product p[]=new Product[5];
	
	 
	 for(int i=0;i<p.length;i++)
	 {
		  p[i]=new Product();
		  
		  System.out.println("Enter the id name price :");
		  int id=sc.nextInt();
		  sc.nextLine();
		  String name=sc.nextLine();
		  double price=sc.nextInt();
		  
		   p[i].setId(id);
		   p[i].setName(name);
		   p[i].setPrice(price);
		 
 	 }
	  Dis d=new Dis();
	  d.DiscountPrice(p);
	}
}
