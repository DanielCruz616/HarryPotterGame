/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package harrypottergame.wizards;
import harrypottergame.spellbehaviour.WingardiumLeviosa;

public class HermioneGranger extends Wizard{
    
    public HermioneGranger(){
        spellBehaviour = new WingardiumLeviosa();
        health = 150;
        mana = 250;
    }
    
    @Override
    public void display(){
        System.out.println("Look it's Hermione Granger :D");
    }
}
