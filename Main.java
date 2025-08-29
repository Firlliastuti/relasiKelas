/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package processor;

/**
 *
 * @author ASUS
 */
public class Main {
    public static void main(String[]argv){
        Processor p = new Processor("Intel  P4", 3, 1.8);
        Laptop l  = new Laptop("Toshiba", p);
        l.tampilData();
        
        Laptop l1 = new Laptop("HP", new Processor("AMD Turian", 2.2,1.6));
        l1.tampilData();
    }
}
