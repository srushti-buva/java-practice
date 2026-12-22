package com.tka;
import java.util.*;

public class Menu_Driven_program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer>List=new ArrayList<>();
		int choice;
		do {
			System.out.println("\n=======COLLECTION MENU");
            System.out.println("1. Add Element");
            System.out.println("2. Display Element");
            System.out.println("3. Remove Element");
            System.out.println("4. Search Element");
            System.out.println("5. Update Element");
            System.out.println("6. Sort Element");
            System.out.println("7. Display Size");
            System.out.println("8. Clear All Element");
            System.out.println("9.Exit");
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();
            switch(choice) {
            case 1 :
            	System.out.println("Enter Element :");
            	int num =sc.nextInt();
            	List.add(num);
            	System.out.println("Elements Added Succesfully");
            	break;
            case 2 :
            	System.out.println("Elements: "+List);
            	break;
            case 3 :
            	System.out.println("Enter Elements to remove: ");
            	int rem=sc.nextInt();
            	if(List.remove(Integer.valueOf(rem))) {
            		System.out.println("Elements removed");
            	}else {
            		System.out.println("Elements not found");
            	}
            	break;
            case 4 :
            	System.out.println("Enter Elements to search: ");
            	int search=sc.nextInt();
            	if(List.contains(search)) {
            		System.out.println("Elements found");
            	}else {
            		System.out.println("Elemtns Not Found");
            	}
            	break;
            case 5 :
            	System.out.println("Enter index: ");
            	int index=sc.nextInt();
            	if(index >=0 && index <List.size()) {
            		System.out.println("Enter new value: ");
            		int value = sc.nextInt();
            		List.set(index, value);
            		System.out.println("Elemnts Updated");
            	}else {
            		System.out.println("Invalid Index");
            		
            	}
            	break;
            case 6 :
            	Collections.sort(List);
            	System.out.println("Sorted List: "+List);
            	break;
            case 7 :
            	System.out.println("Size: "+List.size());
            	break;
            case 8 :
            	List.clear();
            	System.out.println("All elements cleared");
            	break;
            case 9 :
            	System.out.println("Thank you!");
            	break;
           default:
        	   System.out.println("Invalid Choice");
        	   
            }
		}while(choice !=9);
		sc.close();
		
	}

}
