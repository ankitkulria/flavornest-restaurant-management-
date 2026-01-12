package main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

import dao.MenuItemDAO;
import dao.MenuItemDAOImplement;
import model.MenuItem;


public class App {
		public static void main(String[] args) {
			try(BufferedReader br=new BufferedReader(new InputStreamReader(System.in)))
			{
				MenuItemDAO dao=new MenuItemDAOImplement();
				int choice;
				do
				{
					System.out.println("\n===== Restaurant Management System =====");
		            System.out.println("1. Insert Item");
		            System.out.println("2. Update Item");
		            System.out.println("3.Select One Item By ID");
		            System.out.println("4. Delete Item");
		            System.out.println("5. View Items");
		            System.out.println("6. Exit");
		            System.out.print("Enter your choice: ");
		            choice=Integer.parseInt(br.readLine());
		            
		            if(choice==1)
		            {

		                System.out.print("Enter item name: ");
		                String name = br.readLine();

		                System.out.print("Enter category: ");
		                String category = br.readLine();

		                System.out.print("Enter price: ");
		                double price = Double.parseDouble(br.readLine());
		                
		                MenuItem item=new MenuItem();
		                item.setItemName(name);
		                item.setItemCategory(category);
		                item.setItemPrice(price);
		                boolean inserted=dao.addItem(item);
		                if(inserted)
		                		System.out.println("Item inserted successfully");
		                else
		                		System.out.println("Failed to insert item");
		            }
		            if(choice==2)
		            {
		            		System.out.print("Enter ID:");
		            		int itemId=Integer.parseInt(br.readLine());
		            		MenuItem existingItem=dao.getElementById(itemId);
		            		if(existingItem==null)
		            		{
		            			System.out.println("Item not Found. Operation cancelled");
		            			continue;
		            		}
		            		System.out.println("Enter fields to be updated(separated by comma(,)):");
		            		String updateField=br.readLine();
		            		String[] fields=updateField.split(",");
		            		for(String f:fields)
		            		{
		            			f=f.trim().toLowerCase();
		            			switch(f)
		            			{
		            			case "name":
		            			{
		            				System.out.println("Enter new name:");
		            				String newname=br.readLine();
		            				dao.updateName(itemId, newname);
		            				break;
		            			}
		            			case "category":
		            			{
		            				System.out.println("Enter new Category:");
		            				String newCategory=br.readLine();
		            				dao.updateCategory(itemId, newCategory);
		            				break;
		            			}
		            			case "price":
		            			{
		            				System.out.println("Enter new Price:");
		            				double newprice=Double.parseDouble(br.readLine());
		            				dao.updatePrice(itemId, newprice);
		            				break;
		            			}
		            			default:
		            				System.out.println("Invalid Field");
		            			}
		            			
		            		}
		            }
		            if(choice==3)
		            {
		            	System.out.print("Enter ID to view Item:");
		            	int itemId=Integer.parseInt(br.readLine());
		            	MenuItem item=dao.getElementById(itemId);
		            	if(item==null)
		            	{
		            		System.out.println("Item not Found");
		            	}
		            	else
		            		System.out.println("<<----Item Details---->>");
		            		System.out.println(" ID: "+item.getItemId()+" Name: "+item.getItemName()+" Category: "+item.getItemCategory()+" Price: Rs."+item.getItemPrice());
		            }
		            if(choice==4)
		            {
		            		System.out.print("Enter ID:");
		            		int itemId=Integer.parseInt(br.readLine());
		            		MenuItem existingItem=dao.getElementById(itemId);
		            		if(existingItem==null)
		            		{
		            			System.out.println("Item not Found. Operation cancelled");
		            			continue;
		            		}
		            		boolean deleted=false;
		            		if(existingItem!=null)
		            		{
		            			deleted=dao.deleteItem(itemId);
		            		}
		            		if(deleted)
		            			System.out.println("Item deleted successfully");
		            		else
		            			System.out.println("Unable to Delete Item");
		            }
		            if(choice==5)
		            {
		            		List<MenuItem> items=dao.getAllElements();
		            		if(items.isEmpty())
		            			System.out.println("No items found!!");
		            		else
		            		{
		            			System.out.println("-------------------------------------------------");
		            	        System.out.printf("%-5s %-20s %-15s %-8s",
		            	                "ID", "Name", "Category", "Price");
		            	        System.out.println();
		            	        System.out.println("-------------------------------------------------");
		            	        for(MenuItem i:items)
		            	        {
		            	        		System.out.printf("%-5d %-20s %-15s %-8.2f",i.getItemId(),i.getItemName(),i.getItemCategory(),i.getItemPrice());
		            	        		System.out.println();
		            	        		
		            	        }
		            		}
		            }
		            if(choice!=6)
		            {
		            	System.out.println("Press Enter to Continue");
		            	br.readLine();
		            }
				}
				while(choice!=6);
				System.out.println("Applcation Closed");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
}
