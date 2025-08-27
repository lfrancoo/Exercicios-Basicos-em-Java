/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lucas
 */
import javax.swing.JOptionPane;

public class Lt01_ex40 {
    public static void main(String[] args) {
        
        int n1, n2, i, j;
        boolean primo;
        
        n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite outro número: "));
        
        // Garantir que n1 seja o menor
        if (n1 > n2) {
            i = n1;
            n1 = n2;
            n2 = i;    
        }

        // Laço correto
        for (i = n1; i <= n2; i++) {
            if (i > 1) {
                primo = true;
                for (j = 2; j <= i / 2; j++) {
                    if (i % j == 0) {
                        primo = false;
                        break; // já achou divisor, pode parar
                    }
                }
                if (primo) {
                    JOptionPane.showMessageDialog(null, "Número primo: " + i);
                }
            }
        }
    }
}
