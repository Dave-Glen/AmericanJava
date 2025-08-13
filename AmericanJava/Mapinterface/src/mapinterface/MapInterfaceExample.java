package mapinterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;

public class MapInterfaceExample {

	public static void main(String[] args) {
		
		
		//Test
		List<Integer>nums = new ArrayList<>();
		nums.add(2);
		nums.add(1);
		nums.add(0);
		nums.remove(0);
		nums.set(1, 3);
		System.out.println(nums);
		
		
		
		
		
		
		
		
		
		/*
		//HashMap
		HashMap<String, Integer> agesMap = new HashMap<String, Integer>();
		
		agesMap.put("Alex", 40);
		agesMap.put("James", 20);
		agesMap.put("Ronaldo", 35);
		agesMap.put("Marry", 25);

		System.out.println("agesMap = "+ agesMap);
		
		
		//LinkedHashMap
		LinkedHashMap<String, String> colorsMap = new LinkedHashMap<String, String>();
		
		colorsMap.put("BMW", "Blue");
		colorsMap.put("Opel", "Green");
		colorsMap.put("Ferrari", "Red");
		colorsMap.put("Ferrari", "White");
		colorsMap.put("Mercedes", "Black");
		
		System.out.println("colorMap = " + colorsMap);
		*/
		
		/*
		
		//TreeMap
		TreeMap<Integer, String> phoneCodes = new TreeMap<Integer, String>();
		
		phoneCodes.put(90, "Turkey");
		phoneCodes.put(44, "United Kingdom");
		phoneCodes.put(33, "France");
		phoneCodes.put(49, "Germany");
		phoneCodes.put(20, "Egypt");
		phoneCodes.put(49, "Germany");
		phoneCodes.put(91, "India");

		System.out.println("phoneCodes = " + phoneCodes);
//		System.out.println("Descending Map = " + phoneCodes.descendingMap());
//	    System.out.println("Descending Key Set = " + phoneCodes.descendingKeySet());
		
		phoneCodes.remove(44);
		
		for (Map.Entry<Integer, String> phoneCodeEntry : phoneCodes.entrySet()) {
			
			System.out.println(phoneCodeEntry.getKey() + " is phone code of the " + phoneCodeEntry.getValue());
			
		}
		
		*/
		
		
		
		
		/*

		Map<String, Integer> carsMap = new HashMap<String, Integer>();
		
		carsMap.put("Mercedes", 40000 );
		carsMap.put("Ferrari", 35000);
		carsMap.put("BMW", 30000);
		carsMap.put("BMW", 25000);
		carsMap.put("Ford", 20000);
		
		System.out.println("carsMap = "+ carsMap);
//		System.out.println("Price of BMW = "+ carsMap.get("BMW"));
		
		carsMap.remove("Ford");
		carsMap.replace("Mercedes", 45000);
		
		System.out.println("carsMap = "+ carsMap);
		
		
		/*
		for (String car : carsMap.keySet()) {
			
			System.out.println("Price of "+ car + " is "+ carsMap.get(car));
		}
		
		
		for (Map.Entry<String, Integer> mapEntry : carsMap.entrySet()) {
			
			System.out.println("Price of "+ mapEntry.getKey() + " is "+ mapEntry.getValue());

		}
	*/	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
