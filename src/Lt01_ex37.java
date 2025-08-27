/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dti
 */
import javax.swing.JOptionPane;
public class Lt01_ex37 {
    public static void main(String[] args){
        
        int n,termo1,termo2,termo3,i;
        n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro: "));
        termo1=0;
        termo2=1;
        
        for (i=1; i<=n ;i++){
            termo3=termo1+termo2;
            termo1 = termo2;
            termo2 = termo3;
            JOptionPane.showMessageDialog(null, "A série fibonnaci: "+termo3);
        }
    }
    
}
