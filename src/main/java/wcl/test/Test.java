package wcl.test;

import wcl.*;

public class Test {
    public static void Print(String Message){ System.out.println(Message); }

    public static void main(String [] args){
        Vector4f test = new Vector4f(0);

        for(float i = 0; i < 101; i++){
            Vector4f test2 = test.Clone().Lerp(new Vector4f(1,2,3,4),i/100);

            Print(test2.toString());
        }

        Print("---------------");

        test = new Vector4f(0,1,0,1);
        test.RotateDeg(90);
        Print(test.toString());
    }
}
