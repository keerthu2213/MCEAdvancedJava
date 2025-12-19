package edu.mce.keerthana.mobileshop;

import edu.mce.keerthana.mobileshop.models.Mobile;
import edu.mce.keerthana.mobileshop.services.MobileService;
import edu.mce.keerthana.mobileshop.services.StreamServices;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() {

       /* MobileService service = new MobileService();
        Scanner scan = new Scanner(System.in);

        int choice = 0;

        while (choice != 6) {

            System.out.println(
                    "1.Create, 2.Read All, 3.Update, 4.Delete, 5.Read One, 6.Exit. Enter Your Choice:"
            );

            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {

                case 1:
                    service.createMobile();
                    break;

                case 2:
                    service.readMobiles();
                    break;

                case 3:
                    service.updateMobile();
                    break;

                case 4:
                    service.deleteMobile();
                    break;

                case 5:
                    service.readMobile();
                    break;

                default:
                    choice = 6;
            }
        }

        System.out.println("EXIT");*/


        StreamServices ss =new StreamServices();
        ss.filterMobilesByBrand();
        ss.filterMobilesByPrice();

        ss.showAllMobiles();

    }
}
