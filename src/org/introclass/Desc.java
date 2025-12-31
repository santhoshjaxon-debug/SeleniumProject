package org.introclass;

public class Desc {
    public static void main(String[] args) {

        int a[] = {110, 80, 60, 50, 70, 40};

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {

                if (a[i] > a[j]) {
                    
                    a[i] = a[i] + a[j];
                    a[j] = a[i] - a[j];
                    a[i] = a[i] - a[j];
                }
            }
        }

        for (int i : a) {
            System.out.println(i);
        }
    }
}
