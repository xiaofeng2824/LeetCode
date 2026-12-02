package myArray;

import java.util.ArrayList;
import java.util.List;

public class ProductOfNumbers {

    List<Integer> products = new ArrayList<Integer>();

    public ProductOfNumbers() {  
    }
    
    public void add(int num) {
        if(products.size() == 0){
            products.add(num);
        }else{
            products.add(num * products.get(products.size() - 1));
        }
    }
    
    public int getProduct(int k) {
        return products.get(k-1);
    }
}
