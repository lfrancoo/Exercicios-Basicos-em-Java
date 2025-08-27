/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dti
 */
import javax.swing.JOptionPane;
public class Lt01_ex35 {
    public static void main(String[] args){
        
        int n1,n2,i,maior,menor;
        double soma;
        
        n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite outro número inteiro: "));
        i=1;
        
        if (n1 > n2){
            maior=n1;
            menor=n2;
        } else {
            maior = n2;
            menor = n1;
        
            }
        
        soma = 0;
        for (i=menor+1;i<=maior;i++){
            if (i%2 != 0){
                soma += i;
            }    
          
        }
            
       JOptionPane.showMessageDialog(null,"A soma dos impares é: "+soma);
      
    }
    
}
