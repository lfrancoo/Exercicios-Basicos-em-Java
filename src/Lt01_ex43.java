/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lucas
 */
import javax.swing.JOptionPane;

public class Lt01_ex43 {
    public static void main(String[] args) {
        
        double alt_ana, alt_maria;
        int cresc_ana, cresc_maria, anos;
        
        anos = 0;
        alt_ana = 1.10 * 100;   // altura em cm
        alt_maria = 1.50 * 100; // altura em cm
        cresc_ana = 3;   // cm por ano
        cresc_maria = 2; // cm por ano
        
        while (alt_ana <= alt_maria) {
            alt_ana = alt_ana + cresc_ana;
            alt_maria = alt_maria + cresc_maria;
            anos++;
        }
        
        JOptionPane.showMessageDialog(null, "Anos necessários = " + anos);
    }
}


