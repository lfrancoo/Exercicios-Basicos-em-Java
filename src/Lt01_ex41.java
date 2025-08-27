/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lucas
 */

import javax.swing.JOptionPane;

public class Lt01_ex41 {
    public static void main(String[] args) {
        
        int d1, d2, result, possib;
        
        possib = 0;
        
        for (d1 = 1; d1 <= 6; d1++) {
            d2 = 7 - d1; // o segundo dado que complementa a soma 7
            result = d1 + d2;
            
            // validar se o segundo dado também é entre 1 e 6
            if (d2 >= 1 && d2 <= 6 && result == 7) {
                possib++;
                JOptionPane.showMessageDialog(null, "Dado 1: " + d1 + " | Dado 2: " + d2);
            }
        }
        
        JOptionPane.showMessageDialog(null, "Total de possibilidades: " + possib);
    }
}

