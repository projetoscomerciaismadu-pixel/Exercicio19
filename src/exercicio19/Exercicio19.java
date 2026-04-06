/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercicio19;

import javax.swing.JOptionPane;

/**
 *
 * @author mmadu
 */

public class Exercicio19 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int n = Integer.parseInt(JOptionPane.showInputDialog("digite o numero de vezes:"));
        String frase= JOptionPane.showInputDialog(null, "digite a frase:" );

 int i = 0;
         while(i<n){
             JOptionPane.showMessageDialog(null, "frase" +frase);
             i++;   
         }
// TODO code application logic here
    }
    
}
