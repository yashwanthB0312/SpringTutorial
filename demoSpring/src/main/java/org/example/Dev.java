package org.example;
public class Dev {
//    private Laptop laptop;
//    public Laptop getLaptop() {
//        return laptop;
//    }
//
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }
//    public Dev(Laptop laptop) {
//        this.laptop = laptop;
//        build();
//    }
    private Computer comp;

    public Computer getComp() {
        return comp;
    }

    public void setComp(Computer comp) {
        this.comp = comp;
    }

    public Dev(){
        System.out.println("Hello, Developers...");
    }

    public void build(){
        comp.build();
    }
}
