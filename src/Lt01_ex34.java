/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dti
 */
import javax.swing.JOptionPane;
public class Lt01_ex34 {
    public static void main(String[] args){
        
        int n,i;
        
        
        n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro: "));
        i=1;
        
        
       
        while (i<=10){
            
            JOptionPane.showMessageDialog(null,"A tabuada do numero é "+n+"x"+i+"="+n*i);
            i++;
            
        }
       
      
    }
    
}
 


