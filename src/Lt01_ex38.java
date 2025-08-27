/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dti
 */
import javax.swing.JOptionPane;
public class Lt01_ex38 {
    public static void main(String[] args){
        
        int maior,menor,n,i;
        
        maior =0;
        menor=9999;
        for (i=1;i<=100;i++){
          n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro: "));
          if (n>maior){
              maior=n;
          }
          if (n < menor){
              menor=n;
              
          }
          
        }
       JOptionPane.showMessageDialog(null, "O maior é "+maior+ " e o menor é "+menor); 
    }
    
}
