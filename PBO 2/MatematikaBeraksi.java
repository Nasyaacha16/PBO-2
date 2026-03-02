/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nasya Putri Anjani
 */
class MatematikaBeraksi {
    public static void main(String[]args){
        Matematika mtk = new Matematika();
        
        int a, b;
        a = 20; b=10;
        System.out.println("Pertambahan : " + a + "+" + b + "=" + mtk.pertambahan(a,b));
        a = 10; b =5;
        System.out.println("Pengurangan : " + a + "-" + b + "=" + mtk.pengurangan(a,b));
        a=10; b=3;
        System.out.println("Perkalian   : " + a + "*" + b + "=" + mtk.perkalian(a,b));
        a=21; b=2;
        System.out.println("Pembagian   : " + a + "/" + b + "=" + mtk.pembagian(a,b));
       
    }
}




