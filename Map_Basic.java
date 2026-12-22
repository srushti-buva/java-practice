package com.map;
import java.util.HashMap;
import java.util.Map;
public class Map_Basic {
	public static void main(String[] args) {
		HashMap<Integer,String>map=new HashMap<>();
		map.put(101, "Rahul");
		map.put(102,"Ram");
		map.put(103,"Shreya");
		map.put(104, "Sneha");
		for(Map.Entry<Integer,String> entry:map.entrySet()) {
			System.out.println(entry.getKey() + "=");
		}
	}

}
