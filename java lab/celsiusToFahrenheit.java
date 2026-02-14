import java.util.*; 

public class celsiusToFahrenheit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int temp,celsius , Fehren;
        System.out.print("Enter the temp : " );
        temp = sc.nextInt();

        Fehren = (temp*9/5)+32;
        celsius = (temp-32)*5/9;

        System.out.println("temp in fehrenheit : "+Fehren);
        System.out.println("temp in celsius : "+celsius);


    }


}
