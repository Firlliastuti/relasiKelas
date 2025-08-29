/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matakuliah;

/**
 *
 * @author ASUS
 */
public class Matakuliah {
    public String namaMK;
    public int sks;
    
    public Matakuliah(String na, int sk){
        namaMK = na;
        sks = sk;
        
    }
    
    public void tampilData(){
        System.out.println("Nama MK = "+namaMK);
        System.out.println("SKS = "+sks);
    }
}
