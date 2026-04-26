import java.util.*;

class Bag {
    private int price;
    private String name;
    private int itemNo;

    public Bag(int itemNo, String name, int price) {
        this.itemNo = itemNo;
        this.name = name;
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public int getItemNo() {
        return itemNo;
    }

    public String getName() {
        return name;
    }
}

public class Cart {
    public static void main(String args[]) {
        Scanner t = new Scanner(System.in);

        int prd;
        int total = 0;

        Bag[] item = {
            new Bag(1,"Laptop",40000),
            new Bag(2,"mobilephones",25000),
            new Bag(3,"handbag",1500),
            new Bag(4,"snadals",2000),
            new Bag(5,"phonecase",700),
            new Bag(6,"charger",2000),
            new Bag(7,"waterbottel",750),
            new Bag(8,"glasses",2500),
            new Bag(9,"Dress",2844),
            new Bag(10,"shoe",2500)
        };

        System.out.println("Select how many products:");
        int num = t.nextInt();

        for(int i = 0; i < num; i++) {
            System.out.println("Enter the product code:");
            prd = t.nextInt();

            boolean found = false;

            for(Bag l : item) {
                if(l.getItemNo() == prd) {
                    System.out.println("Added: " + l.getName() + " - Rs." + l.getPrice());
                    total += l.getPrice();
                    found = true;
                    break;
                }
            }

            if(!found) {
                System.out.println("Invalid product code");
            }
        }

        System.out.println("Total Price = ₹" + total);
    }
}