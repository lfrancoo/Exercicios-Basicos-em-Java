/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lucas
 */
import javax.swing.JOptionPane;

public class Lt01_ex42 {
    public static void main(String[] args) {
        
        int num,den;
        double soma;
        
        soma = 0;
        num=1;
        den=1;
        
        while(num<=50){
            soma = soma +((double)num/den);
            num=num+1;
            den=den+2;
        }
        
        
        JOptionPane.showMessageDialog(null, "Soma = "+soma);
    }
}


