/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dti
 */
import javax.swing.JOptionPane;
public class Lt01_ex33 {
    public static void main(String[] args){
        
        int n,i;
        
        
        n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro: "));
        i=1;
        
        double soma;
        soma=0;
       
        while (i<=n){
            soma += 1.0/i;
            i++;
        }
       
        JOptionPane.showMessageDialog(null,"A soma é: "+soma);
    }
    
}
