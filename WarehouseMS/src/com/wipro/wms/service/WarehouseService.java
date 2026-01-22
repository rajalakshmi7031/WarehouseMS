package com.wipro.wms.service;
import com.wipro.wms.entity.*;
import com.wipro.wms.util.*;
import java.util.*;

public class WarehouseService {
	private ArrayList<Item>item;
	private ArrayList<Location>locations;
	private ArrayList<WarehouseTransaction>transactions;
	public WarehouseService(ArrayList<Item> item, ArrayList<Location> locations,
			ArrayList<WarehouseTransaction> transactions) {
		super();
		this.item = item;
		this.locations = locations;
		this.transactions = transactions;
	}
	public boolean validateItem(String itemId) throws InvalidItemException{
		for(Item item : item) {
			if(item.getItemId().equals(itemId)) {
				return true;
			}
		}
			throw new InvalidItemException("Item not found:"+itemId);
		
	}
	public boolean validateLocation(String locationId) throws InvalidLocationException{
		for(Location lo:locations) {
			if(lo.getLocationId().equals(locationId)) {
				return true;
			}
		}
		throw new InvalidLocationException("Location not found:"+locationId);
	}
	public WarehouseTransaction inbound(String itemId, String locationId, int quantity) throws Exception{
		if(quantity<=0) {
			throw new TransactionException("quantity must be greater than zero");
		}
		validateItem(itemId);
		validateLocation(locationId);
		Item targetItem=null;
		Location targetLocation=null;
		for(Item item:item) {
			if(item.getItemId().equals(itemId)) {
				targetItem=item;
				break;
			}
		}
		for(Location lo:locations) {
			if(lo.getLocationId().equals(locationId)) {
				targetLocation=lo;
				break;
			}
		}
		if(targetLocation.getCurrentLoad()+quantity>targetLocation.getCapacity()) {
			throw new TransactionException("not enough space in location:"+locationId);
		}

		targetItem.setTotalQuantity(targetItem.getTotalQuantity()+quantity);
		targetLocation.setCurrentLoad(targetLocation.getCurrentLoad()+quantity);
		
	
	WarehouseTransaction wt=new WarehouseTransaction("TXN" + (transactions.size() + 1),itemId,locationId,"IN",quantity,"TODAY");
	transactions.add(wt);
    return wt;
}  
	public WarehouseTransaction outbound(String itemId, String locationId, int quantity) throws Exception{
		if(quantity<=0) {
			throw new TransactionException("quantity must be greater than zero");
		}
		validateItem(itemId);
		validateLocation(locationId);
		Item targetItem=null;
		Location targetLocation=null;
		for(Item item:item) {
			if(item.getItemId().equals(itemId)) {
				targetItem=item;
				break;
			}
		}
		for(Location lo:locations) {
			if(lo.getLocationId().equals(locationId)) {
				targetLocation=lo;
				break;
			}
		}
		if (targetLocation.getCurrentLoad() < quantity) {
		    throw new InsufficientStockException("Not enough stock in location: " + locationId);
		}
		if (targetItem.getTotalQuantity() < quantity) {
			throw new InsufficientStockException("Not enough stock for item:"+itemId);
		}

		targetItem.setTotalQuantity(targetItem.getTotalQuantity()-quantity);
		targetLocation.setCurrentLoad(targetLocation.getCurrentLoad()-quantity);
		
	
	WarehouseTransaction wt=new WarehouseTransaction("TXN" + (transactions.size() + 1),itemId,locationId,"OUT",quantity,"TODAY");
	transactions.add(wt);
    return wt;
}  
  public void  printStockSummary() {
	  System.out.println(" STOCK SUMMARY");
       for (Item item : item) {
	        System.out.println("Item ID : " + item.getItemId());
	        System.out.println("Item Name : " + item.getItemName());
	        System.out.println("Category : " + item.getCategory());
	        System.out.println("Total Quantity : " + item.getTotalQuantity());
	        }
	  }
  public void printLocationSummary() {
         System.out.println(" LOCATION SUMMARY");
      for (Location lo : locations) {
            System.out.println("Location ID : " + lo.getLocationId());
	        System.out.println("Description : " + lo.getDescription());
	        System.out.println("Capacity : " + lo.getCapacity());
	        System.out.println("Current Load : " + lo.getCurrentLoad());
          double occupancy = ((double) lo.getCurrentLoad() / lo.getCapacity()) * 100;
            System.out.println("Occupancy : " + occupancy + " %");
	        }
	}
  public void printItemHistory(String itemId) {
	  System.out.println("ITEM HISTORY");
	    System.out.println("Item ID : " + itemId);
	    int count = 0;
       for (WarehouseTransaction wt : transactions) {
	        if (wt.getItemId().equals(itemId)) {
	            System.out.println("Transaction ID : " + wt.getTransactionId());
	            System.out.println("Type : " + wt.getTransactionType());
	            System.out.println("Location : " + wt.getLocationId());
	            System.out.println("Quantity : " + wt.getQuantity());
	            System.out.println("Date : " + wt.getDate());
	            count++;
	        }
	    }
       if (count == 0) {
           System.out.println("No transactions found for this item");
       }
  }
			
}
