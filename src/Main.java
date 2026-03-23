import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        short qt_Products;

        System.out.println("==WELCOME TO OUR PROGRAM==");
        System.out.println("==========================");
        System.out.println("");

        do {
            System.out.print("How many products do you want to insert? Answer: ");
            qt_Products = scan.nextShort();
        } while (qt_Products <= 0);

        String[] nm_Product =  new String[qt_Products];
        Short[] qt_Product = new Short[qt_Products];
        Double[] vl_Product = new Double[qt_Products];

        for(short i = 0; i < qt_Products; i++){
            scan.nextLine();
            do{

                System.out.print("Insert name of "+ (i+1) +"° product: ");
                nm_Product[i] = scan.nextLine();

                if(nm_Product[i].isEmpty()) System.out.println("⚠️ A name can not be empty! ⚠️");

            } while (nm_Product[i].isEmpty());

            do{

                System.out.print("Insert "+ (i+1) +"° product units quantity: ");
                qt_Product[i] = scan.nextShort();

                if(qt_Product[i] <= 0) System.out.println("⚠️ A quantity must be at least 1! ⚠️");

            } while (qt_Product[i] <= 0);

            do{

                System.out.print("Insert the price of "+ (i+1) +"° product: ");
                vl_Product[i] = scan.nextDouble();

                if(vl_Product[i] <= 0.00) System.out.println("⚠️ A product can not be for free! Price must be higher than 0,00 ⚠️");

            } while (vl_Product[i] <= 0.00) ;

            System.out.println("================");
        }

        System.out.println("==PRODUCTS REPORT==");
        System.out.println("================");
        System.out.println("");

        Double vl_Product_Total, vl_General = 0.0, vl_Higher = vl_Product[0], vl_Lower  = vl_Product[0];
        Short qt_Zeroed = 0, qt_Low = 0;

        for(short i = 0; i < qt_Products; i++){
            vl_Product_Total = qt_Product[i] * vl_Product[i];
            System.out.println("Total value of product "+ (i+1) +": "+ vl_Product_Total);

            vl_General += vl_Product_Total;

            if(vl_Product[i] > vl_Higher) vl_Higher = vl_Product[i];
            if(vl_Product[i] < vl_Lower) vl_Lower = vl_Product[i];

            if(qt_Product[i] <= 0){
                qt_Zeroed++;
            }
            else if(qt_Product[i] < 5){
                qt_Low++;
            }
         }

        System.out.println("Total general stock value: " + vl_General);
        System.out.println(("Highest value in stock: " + vl_Higher));
        System.out.println(("Lowest value in stock: " + vl_Lower));

        System.out.println(("Amount of product with 0 stock: " + qt_Zeroed));
        System.out.println(("Amount of product with less than 5 in stock: " + qt_Low));
    }
}