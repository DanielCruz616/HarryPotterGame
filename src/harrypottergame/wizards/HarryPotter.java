/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package harrypottergame.wizards;
import harrypottergame.spellbehaviour.ExpectoPatronum;


public class HarryPotter extends Wizard{
    
    public HarryPotter(){
        spellBehaviour = new ExpectoPatronum();
        health = 200;
        mana = 200;
    }
    
    @Override
    public void display() {
        System.out.println("Look it's Harry Potter :D");
    }
    
}
