package com.tnsif.activitycodes.activities;

public class Test3 {
    int x;

    Test3(int x) {
     this.x = 10; 
    }

    void show() {
        System.out.println(x);
    }
    public static void main(String[] args) {
    	Test3 obj = new Test3(0);
    	obj.show();
    }
}

