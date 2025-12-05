package org.example;

import org.example.list.list;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        var MyList = new list();

        MyList.add(1);
        MyList.add(3);

        for (int i= 0; i < 3; i++) {
            System.out.println(MyList.get(i));
        }





        }
    }
}