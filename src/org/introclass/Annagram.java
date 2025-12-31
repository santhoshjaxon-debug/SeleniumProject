package org.introclass;

import java.util.Arrays;

public class Annagram  {
public static void main(String[] args) {
	
	
	

    String s = "teacher";
    String s1 = "cheater";

    char[] c1 = s.toCharArray();
    char[] c2 = s1.toCharArray();

    Arrays.sort(c1);
    Arrays.sort(c2);

    if (Arrays.equals(c1, c2)) {
        System.out.println("ANAGRAM");
    } else {
        System.out.println("NOT AN ANAGRAM");
    }
}
}