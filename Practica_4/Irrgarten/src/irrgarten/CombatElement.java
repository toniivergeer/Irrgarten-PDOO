/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

/**
 *
 * @author Toni Verger Vallespir
 */
public abstract class CombatElement {
    private float effect;
    private int uses;
    
    public CombatElement(float effect, int uses){
        this.effect = effect;
        this.uses = uses;
    }
    
    protected float produceEffect(){
        float salida = effect;
        if(uses > 0){
            uses--;
        } else{
            salida = 0.0f;
        }
        
        return salida;
    }
    
    public boolean discard(){
        return Dice.discardElement(uses);
      
    }
    
    @Override
    public String toString(){
        return "[p:" + effect + ", u:" + uses + "]";
    }
}

