/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dti
 */
import javax.swing.JOptionPane;
public class Lt01_ex32 {
    public static void main(String[] args){
        
        int n,fat,i;
        n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro: "));
        fat=1;
        i=1;
        while (i<=n){;
        fat = fat * i;
        i++;
        }
        JOptionPane.showMessageDialog(null,"O fatorial do número é: "+fat);
    }
    
}
