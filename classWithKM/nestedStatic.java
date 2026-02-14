class outerClass {
    static int x = 10;
    int y = 20;         //instance variable
    private static int z = 30 ;

    static class NestedClass{
        void show(){
            System.out.println("Value of x :"+ x);
            // System.out.println("Value of y :"+ y);
            System.out.println("Value of z :"+ z);
            outerClass obj = new outerClass();   // class obj of outer class
            System.out.println("Value of y :"+ obj.y);
        }
    }
}
public class nestedStatic{             //driver class
    public static void main(String [] a ){
        outerClass.NestedClass object = new outerClass.NestedClass();
        object.show();
    }
}

