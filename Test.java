
import java.util.Scanner;

class Dmart {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your name");
        String name = sc.next();

        System.out.println("enter your surname");
        String surname = sc.next();

        System.out.println("what is your gender either male or female");
        String gender = sc.next();

        System.out.println("enter first item name");
        String item1 = sc.next();

        System.out.println("enter first item quantity");
        int quantity1 = sc.nextInt();

        System.out.println("enter second item name");
        String item2 = sc.next();

        System.out.println("enter second item quantity");
        int quantity2 = sc.nextInt();

        System.out.println("enter third item name");
        String item3 = sc.next();

        System.out.println("enter third item quantity");
        int quantity3 = sc.nextInt();

        System.out.println("enter fourth item name");
        String item4 = sc.next();

        System.out.println("enter fourth item quantity");
        int quantity4 = sc.nextInt();

        System.out.println("enter fifth item name");
        String item5 = sc.next();

        System.out.println("enter fifth item quantity");
        int quantity5 = sc.nextInt();

        System.out.println("enter sixth item name");
        String item6 = sc.next();

        System.out.println("enter sixth item quantity");
        int quantity6 = sc.nextInt();

        System.out.println("enter seventh item name");
        String item7 = sc.next();

        System.out.println("enter seventh item quantity");
        int quantity7 = sc.nextInt();

        System.out.println("enter eighth item name");
        String item8 = sc.next();

        System.out.println("enter eighth item quantity");
        int quantity8 = sc.nextInt();

        System.out.println("enter ninth item name");
        String item9 = sc.next();

        System.out.println("enter ninth item quantity");
        int quantity9 = sc.nextInt();

        System.out.println("enter tenth item name");
        String item10 = sc.next();

        System.out.println("enter tenth item quantity");
        int quantity10 = sc.nextInt();

        int cost1 = 10, cost2 = 20, cost3 = 30, cost4 = 40, cost5 = 50, cost6 = 60, cost7 = 70, cost8 = 80, cost9 = 90, cost10 = 100;
        double total1, total2, total3, total4, total5, total6, total7, total8, total9, total10;
        double afdis1, afdis2, afdis3, afdis4, afdis5, afdis6, afdis7, afdis8, afdis9, afdis10;

        if (quantity1 > 4) {
            double dis1 = cost1 * quantity1 * 5 / 100;
            total1 = cost1 * quantity1;
            afdis1 = cost1 * quantity1 - dis1;
        } else {
            total1 = cost1 * quantity1;
            afdis1 = total1;
        }
        total2 = cost2 * quantity2;
        afdis2 = total2;
        total3 = cost3 * quantity3;
        afdis3 = total3;
        total4 = cost3 * quantity4;
        afdis4 = total4;

        total5 = cost5 * quantity5;
        double dis2 = total5 * 10 / 100;
        afdis5 = total5 - dis2;

        total6 = cost6 * quantity6;
        afdis6 = total6;
        total7 = cost7 * quantity7;
        afdis7 = total7;
        total8 = cost8 * quantity8;
        afdis8 = total8;
        total9 = cost9 * quantity9;
        afdis9 = total9;

        total10 = cost10 * quantity10;
        double dis3 = total10 * 15 / 100;
        afdis10 = total10 - dis3;

        double total = total1 + total2 + total3 + total4 + total5 + total6 + total7 + total8 + total9 + total10;
        double discounted_total = afdis1 + afdis2 + afdis3 + afdis4 + afdis5 + afdis6 + afdis7 + afdis8 + afdis9 + afdis10;

        double dis4 = 0;
        if (discounted_total > 10000) {
            dis4 = discounted_total * 15 / 100;
        } else if (discounted_total >= 5000) {
            dis4 = discounted_total * 10 / 100;
        }

        discounted_total = discounted_total - dis4;

        double grand_total = total;

        double tgst = total * 10 / 100;
        grand_total = grand_total + tgst;

        double gst = discounted_total * 10 / 100;
        double grand_discounted_total = discounted_total + gst;

        System.out.println("do you want a carry beg: (yes/no)");
        String carrybeg = sc.next();

        double beg_price = 0;
        if (carrybeg.equals("yes")) {
            beg_price = beg_price + 10;
            grand_discounted_total += 10;
            grand_total += 10;
        }

        String gift;
        if (gender.equals("female")) {
            gift = "Cadeberry"; 
        }else {
            gift = "Ladger Wallet";
        }

        System.out.println("\t\t\t\tD-Mart");
        System.out.print("Name : " + name);
        System.out.print(" " + surname);
        System.out.println("\t\t\t\t\tDate: 12/9/2022");
        System.out.println("-----------------------------------------------------------------------------");
        System.out.println("Item Name    Quantity    Price    Total    After-Discount ");
        System.out.println(item1 + "           " + quantity1 + "          " + cost1 + "          " + total1 + "Rs" + "          " + afdis1 + "Rs");

        System.out.println(item2 + "           " + quantity2 + "          " + cost2 + "          " + total2 + "Rs" + "          " + afdis2 + "Rs");

        System.out.println(item3 + "           " + quantity3 + "          " + cost3 + "          " + total3 + "Rs" + "          " + afdis3 + "Rs");

        System.out.println(item4 + "           " + quantity4 + "          " + cost4 + "          " + total4 + "Rs" + "          " + afdis4 + "Rs");

        System.out.println(item5 + "           " + quantity5 + "          " + cost5 + "          " + total5 + "Rs" + "          " + afdis5 + "Rs");
        System.out.println(item6 + "           " + quantity6 + "          " + cost6 + "          " + total6 + "Rs" + "          " + afdis6 + "Rs");
        System.out.println(item7 + "           " + quantity7 + "          " + cost7 + "          " + total7 + "Rs" + "          " + afdis7 + "Rs");
        System.out.println(item8 + "           " + quantity8 + "          " + cost8 + "          " + total8 + "Rs" + "          " + afdis8 + "Rs");
        System.out.println(item9 + "           " + quantity9 + "          " + cost9 + "          " + total9 + "Rs" + "          " + afdis9 + "Rs");
        System.out.println(item10 + "           " + quantity10 + "        " + cost10 + "         " + total10 + "Rs" + "         " + afdis10 + "Rs");

        System.out.println("-------------------------------------------------------------------------------");
        System.out.println("\t\t\t\tA.P\t\tD.P");
        System.out.println("\t\t\t\t" + total + "\t\t" + discounted_total);
        System.out.println("Gift :- " + gift + "\t\t0.00\t\t0.00");
        System.out.println("Carry Bag : " + carrybeg + "\t\t\t" + beg_price + "\t\t" + beg_price);
        System.out.println("GST (10%)\t\t\t" + tgst + "\t\t" + gst);
        System.out.println("-------------------------------------------------------------------------------");
        System.out.println("\t\t\t\t" + grand_total + "\t\t" + grand_discounted_total + " RS");
        System.out.println("\t\tThank You");
        System.out.println("\t\t To Visit Us");
        System.out.println("\t\t    D-Mart");

        System.out.println("-------------------------------------------------------------------------------");

        sc.close();
    }
}
