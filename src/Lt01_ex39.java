/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dti
 */
import javax.swing.JOptionPane;


public class Lt01_ex39 {
    public static void main(String[] args){
        
        double total = 0;   
        int casas = 1;    
        double graos;      
        
            
        while (casas <= 64){
            graos =  Math.pow(2, casas - 1);  
            total += graos;   
            casas++;  
        }    
        
       
        JOptionPane.showMessageDialog(null, "O total de grãos de arroz é: " + total);
    }
}

