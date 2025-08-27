/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lucas
 */
import javax.swing.JOptionPane;

public class Lt01_ex45 {
    public static void main(String[] args) {
        
        int i;
        double soma,termo;
        
        soma = 0.0;
        i=1;
        
        while (i<=15){
            termo = (double)i/(i*i);
            if (i % 2 == 0){
                termo = -termo;
                
            } 
            soma = soma + termo;
            i++;
        }
        
        
        JOptionPane.showMessageDialog(null, "Soma = "+soma);
    }
}



