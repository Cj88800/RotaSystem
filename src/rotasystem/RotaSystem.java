/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rotasystem;

import java.io.IOException;

/**
 *
 * @author Cj20b
 */
public class RotaSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {

        
        Clock clock = new Clock();
        clock.setVisible(false);
        Home home = new Home();
        home.setVisible(true);
        UsefulFunctions Uf = new UsefulFunctions();
        

        
        
        home.setTxtNextPayday(1);
        
        
    }
    
}
