package wcl.test;

import wcl.Vector2f;

public class Test {
    public static void Print(String Message){ System.out.println(Message); }

    public static void main(String [] args){
        Vector2f test = new Vector2f(2);
        //test.Set(5);
        Print(test.x + " | " + test.y);
    }
}
