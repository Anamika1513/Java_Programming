class outerClass {
    static int x = 10;
    int y = 20;         //instance variable
    private static int z = 30 ;

    class NestedClass{
        void show(){
            System.out.println("Value of x :"+ x);
            // System.out.println("Value of y :"+ y);
            System.out.println("Value of z :"+ z);
            // outerClass obj = new outerClass();   // class obj of outer class
            System.out.println("Value of y :"+ y);
        }
    }
}
public class nonStaticInner{             //driver class
    public static void main(String [] a ){
        outerClass obj = new outerClass();
        outerClass.NestedClass object = obj.new NestedClass();
        object.show();
    }
}

