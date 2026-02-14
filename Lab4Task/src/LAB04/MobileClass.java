package LAB04;

public class MobileClass {
    String Name;
    int Ram;
    int Storage;
    String OperatingSystem;


    MobileClass(String Name,int Ram,int Storage,String OperatingSystem){
        this.Name = Name;
        this.Ram = Ram;
        this.Storage = Storage;
        this.OperatingSystem = OperatingSystem;
    }
    MobileClass(){   // default constructor
      this("Unknown",2,8,"Android");
    }
    void Display(){
        System.out.println("The name of mobile phone is:"+Name);
        System.out.println("The ram of mobile phone is:"+Ram);
        System.out.println("The storage of mobile phone is:"+Storage);
        System.out.println("The operating system of mobile phone is:"+OperatingSystem);
    }

    public static void main(String[] args) {
        MobileClass M1 = new MobileClass();
        MobileClass M2 = new MobileClass("OPPO",16,128,"IOS");
        M1.Display();
        M2.Display();
    }

}
