package edu.mce.keerthana.mobileshop.services;

import edu.mce.keerthana.mobileshop.models.Mobile;
import edu.mce.keerthana.mobileshop.repositories.MobileRepository;
import edu.mce.keerthana.mobileshop.utils.BrandFilter;
import edu.mce.keerthana.mobileshop.utils.PriceFilter;

import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

public class StreamServices {
    private MobileRepository repo;
    private Scanner scan;
    private List<Mobile> mobiles;

    public StreamServices() {
        repo = new MobileRepository();
        scan = new Scanner(System.in);
        mobiles = repo.readMobiles();
    }

    public void showAllMobiles() {

        for (int index = 0; index < mobiles.size(); index++) {
            System.out.println(mobiles.get(index));
        }
    }

    public void filterMobilesByBrand() {
        String brand;
        System.out.println("enter name to filter;");
        brand = scan.nextLine();


        mobiles.removeIf(new BrandFilter(brand));

    }

    public void filterMobilesByPrice() {
        Double price;
        System.out.println("enter price to filter;");
        price = scan.nextDouble();
        scan.nextLine();


        mobiles.removeIf(new PriceFilter(price));

    }
}
