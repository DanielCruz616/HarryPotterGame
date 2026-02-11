/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package harrypottergame;
import harrypottergame.spellbehaviour.*;
import harrypottergame.wizards.*;
        
public class HarryPotterGame {

    public static void main(String[] args) {
       
        Wizard harry = new HarryPotter();
        Wizard hermione = new HermioneGranger();
        
        harry.display();
        harry.walk();
        harry.castSpell();
        
        hermione.display();
        hermione.walk();
        hermione.castSpell();
        
        System.out.println("Hermione notice that Harry needs glasses");
        
        hermione.setSpellBehaviour(new OculusReparo());
        hermione.castSpell();
        
    }
    
}
