package com.electronicshop.db;

import com.electronicshop.model.Product;
import lombok.Getter;

import java.util.ArrayList;

public class DbManager {

    @Getter
    private static ArrayList<Product> productsList = new ArrayList<>();

    static {
        productsList.add(new Product(1, "Macbook Pro 16", "M1 PRO, 16gb RAM, 512 SSD", 2000));
        productsList.add(new Product(2, "Macbook Pro 14", "M4 PRO, 16gb RAM, 512 SSD", 2000));
        productsList.add(new Product(3, "Macbook Air 13", "M2, 8gb RAM, 256 SSD", 2000));
        productsList.add(new Product(4, "Macbook Pro 16", "M1 PRO, 16gb RAM, 512 SSD", 2000));
        productsList.add(new Product(5, "Macbook Pro 14", "M4 PRO, 16gb RAM, 512 SSD", 2000));
        productsList.add(new Product(6, "Macbook Air 13", "M2, 8gb RAM, 256 SSD", 2000));
    }
}
