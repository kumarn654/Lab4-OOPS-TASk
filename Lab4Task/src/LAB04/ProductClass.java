package LAB04;

public class ProductClass {
    String Name;
    int Price;

    ProductClass(String Name,int Price){   // parametrized constructor
        this.Name = Name;
        this.Price = Price;
    }
    ProductClass(ProductClass P){
       this.Name = P.Name;
       this.Price = P.Price;
    }
    void UpdatePrice(ProductClass P2){
        P2.Price+=30000;
    }
    void Display(){
        System.out.println("The name of Product is:"+Name);
        System.out.println("The Price of Product is:"+Price);
    }

    public static void main(String[] args) {
        ProductClass P1 = new ProductClass("Washing machine",50000);
        ProductClass P2 = new ProductClass(P1);
        System.out.println("Calling P1 original");
        P1.Display();
        System.out.println("Calling P2 original");
        P2.Display();

        System.out.println("After Updation");
        P2.UpdatePrice(P2);
        System.out.println("Calling P1 after updation");
        P1.Display();
        System.out.println("Calling P2 after updation");
        P2.Display();

    }
}
