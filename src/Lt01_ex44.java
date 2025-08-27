/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lucas
 */
import javax.swing.JOptionPane;

public class Lt01_ex44 {
    public static void main(String[] args) {
        
        int base,expoente,potencia,i;
        
        base = Integer.parseInt(JOptionPane.showInputDialog("Digite um número para base: "));
        expoente = Integer.parseInt(JOptionPane.showInputDialog("Digite um número para o expoente: "));
        potencia=1;
        
        for (i=1;i<=expoente;i++){
            potencia = potencia*base;
        }
        
        JOptionPane.showMessageDialog(null, "Resultado = "+potencia);
    }
}

