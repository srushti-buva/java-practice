package com.tka;
import java.util.ArrayList;
import java.util.Arrays;

public class FindDuplicate {
	public static void main(String[] args) {
		ArrayList <Integer> result = new ArrayList<>();

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(10);
        list.add(20);
        list.add(40);

        ArrayList<Integer> duplicate = new ArrayList<>();

        for(int i = 0; i < list.size(); i++) {

            for(int j = i + 1; j < list.size(); j++) {

                if(list.get(i).equals(list.get(j))) {

                    if(!duplicate.contains(list.get(i))) {
                        duplicate.add(list.get(i));
                    }
                }
            }
        }

        System.out.println(duplicate);
    }
}