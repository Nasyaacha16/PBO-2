/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nasya Putri Anjani
 */
class bingo {
    
    public bingo(){
    bingoCetak();
    }
    
    void bingoCetak(){
    char[]huruf = {'B', 'I', 'N', 'G', 'O'};
    for(int clap = 0; clap <=5; clap++){
    System.out.println("There was a farmer who had a dog,");
    System.out.println("And Bingo was his name-o.");
    
    for(int k = 0; k<6; k++){
        
        for(int i=0; i<huruf.length; i++){
            
           if(i<clap){
               System.out.print("(clap)");
            }else{
               System.out.print(huruf[i]);
            }
    
            if(i< huruf.length - 1){
               System.out.print("-");
            }
        }
        System.out.println();
    }
    System.out.println("And Bingo was his name-o. \n");
    System.out.println();
    }
    }
}
