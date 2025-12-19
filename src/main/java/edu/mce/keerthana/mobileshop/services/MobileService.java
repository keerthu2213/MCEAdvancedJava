package edu.mce.keerthana.mobileshop.services;

import edu.mce.keerthana.mobileshop.models.Mobile;
import edu.mce.keerthana.mobileshop.repositories.MobileRepository;

import java.util.List;
import java.util.Scanner;

public class MobileService {
    private MobileRepository repo;
    private Scanner scan ;

    public MobileService(){
        repo = new MobileRepository();
        scan = new Scanner(System.in);

    }
    public void readMobiles() {
        List<Mobile> mobiles = repo.readMobiles();
        System.out.printf("%-10s%-15s%-25s%-10s%-15s\n", "Id", "Brand", "Model", "Year", "Price");
        for (Mobile mobile : mobiles)
            System.out.println(mobile);
    }
    public void createMobile() {
        Mobile mobile = new Mobile();

        System.out.print("Enter Mobile Brand: ");
        mobile.setBrand(scan.nextLine());

        System.out.print("Enter Mobile Model: ");
        mobile.setModel(scan.nextLine());

        System.out.print("Enter Mobile Year Launched: ");
        mobile.setYearLaunched(scan.nextInt());
        scan.nextLine();

        System.out.print("Enter Mobile Price: ");
        mobile.setPrice(scan.nextDouble());
        scan.nextLine();

        repo.createMobile(mobile);
        System.out.println("Mobile Created Successfully");
    }
    public void updateMobile() {
        Mobile mobile = new Mobile();
        System.out.println("Enter Mobile Id to Update:");mobile.setId(scan.nextLong());scan.nextLine();
        System.out.print("Enter Updated Mobile Brand value: ");mobile.setBrand(scan.nextLine());
        System.out.print("Enter Updated Mobile Model value: ");mobile.setModel(scan.nextLine());
        System.out.print("Enter Updated Mobile Year Launched value: ");mobile.setYearLaunched(scan.nextInt());scan.nextLine();
        System.out.print("Enter Updated Mobile Price value: ");mobile.setPrice(scan.nextDouble());scan.nextLine();

        repo.updateMobile(mobile);
        System.out.println("Mobile Updated Successfully");
    }

    public void deleteMobile(){
        Long id ;
        System.out.println("enter mob id to delete:");id=scan.nextLong();
        scan.nextLine();
        repo.deleteMobile(id);
        System.out.println("mobile deleted sucessfully");
    }

    public void readMobile() {

        Long id;

        System.out.println("Enter Mobile Id:");
        id = scan.nextLong();
        scan.nextLine();

        Mobile mobile = repo.readMobile(id);

        System.out.printf(
                "%-10s%-15s%-25s%-10s%-15s%n",
                "Id", "Brand", "Model", "Year", "Price"
        );

        System.out.println(mobile);
    }
}




