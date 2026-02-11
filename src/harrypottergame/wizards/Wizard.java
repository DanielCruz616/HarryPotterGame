/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package harrypottergame.wizards;
import harrypottergame.spellbehaviour.SpellBehaviour;

public abstract class Wizard {
    
    SpellBehaviour spellBehaviour;
    public int health;
    public int mana;
    
    public void castSpell(){
        spellBehaviour.cast();
    }
    public abstract void display();
    
    public void walk(){
        System.out.println("Walk Walk Walk");
    }
    
    public void setSpellBehaviour(SpellBehaviour sp){
        this.spellBehaviour = sp;
    }
    public int getHealth(){
        return health;
    }
    public int getMana(){
        return mana;
    }
    public void setHealth(int hp){
        this.health = hp;
    }
    public void setMana(int mn){
        this.mana = mn;
    }
    
}
