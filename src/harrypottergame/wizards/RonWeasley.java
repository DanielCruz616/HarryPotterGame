/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package harrypottergame.wizards;
import harrypottergame.spellbehaviour.Expelliarmus;

public class RonWeasley extends Wizard{
    
    public RonWeasley(){
        spellBehaviour = new Expelliarmus();
        health = 250;
        mana = 150;
    }
    
    @Override
    public void display(){
        System.out.println("Look it's Ron Weasley :D");
    }
}