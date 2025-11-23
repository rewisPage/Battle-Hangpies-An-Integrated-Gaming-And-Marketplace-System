package models;

import java.util.UUID;

// This class define the Attributes and Characteristics of a Hangpie
// This class implements the public interface Comparable<T> used for sorting objects
public class Hangpie extends Character implements Comparable<Hangpie>
{
	// UUID used for Marketplace
	private String uniqueId;
	
	// Product ID used exclusively in Shop
	private String productId;
	
	// Hangpie's description
	private String description;
	
	// For the marketplace
	private double price;	

	// Hangpie constructor to be used in defining a particular Hangpie
	public Hangpie(String id, String name, String description, double price, int maxHealth, int level, int attackPower)
	{
		super(name, maxHealth, level, attackPower);	// Calls the parent (Character) constructor using "super" keyword
		this.productId = id;
		this.description = description;
		this.price = price;
	}

	/* This is a Copy constructor.
	 * It serves as the local copy of products of the user.
	 * Its purpose is to store owned hangpie/s to the Inventory.
	 * Having a local copy of products can allow the user to modify their own Hangpie's data without affecting the Shop Product data. 
	 * This is used to prevent data manipulation to the product list in shop.
	 */
	public Hangpie (Hangpie localCopy)
	{
		// super keyword for the Character constructor
		super(localCopy.getName(), localCopy.getMaxHealth(), localCopy.getLevel(), localCopy.getAttackPower());
		
		// Generate random UUID. Used UUID Class
		this.uniqueId = UUID.randomUUID().toString();
		
		this.productId = localCopy.productId;
		this.description = localCopy.description;
		this.price = localCopy.price;
	}
	
	@Override
	// This method is used to display this object to the Shop easily
	public String toString()
	{
		String format = String.format("[%s]\t%s\t\tLvl:%d\t(HP:%d, Atk:%d)\t[Price: %.2fG]\t%s",
				productId, name, level, maxHealth, attackPower, price, description);
		
		return format; 
	}
	
	@Override
	// This is a sorting method used to sort out Products by its Product ID
	// It can be used to sort the Product list to ascending or descending
	public int compareTo(Hangpie other)
	{
		return this.productId.compareTo(other.getId());
	}

	// Getter Methods
	public String getUniqueId()
	{
		return uniqueId;
	}
	
	public String getId()
	{
		return productId;
	}

	public double getPrice()
	{
		return price;
	}

	public String getDescription()
	{
		return description;
	}


	// Setter Method
	public void setUniqueId(String uniqueId)
	{
		this.uniqueId = uniqueId;
	}
	
	public void setPrice(double price)
	{
		this.price = price;
	}

	public void setDescription(String description)
	{
		this.description = description;
	}
}
