/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dti
 */
import javax.swing.JOptionPane;
public class Lt01_ex36 {
    public static void main(String[] args){
        
        int n,i,fat;
        double soma;
        
        i=1;
        fat=1;
        soma=1;
        n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro: "));
       
        while (i<=n){
            i++;
            fat *= i;
            soma += 1.0/i;
            
        }
       
        JOptionPane.showMessageDialog(null,"A soma é: "+soma);
    }
    
}

