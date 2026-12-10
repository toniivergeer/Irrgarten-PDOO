/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

/**
 *
 * @author Toni Verger Vallespir
 */
public class Shield extends CombatElement {
    
    // ----------------- DECLARACION VARIABLES -----------------
    
    // Las hereda de la clase padre.
    
    // ----------------- CONSTRUCTOR -----------------
    
    public Shield(float protection, int uses){
        super(protection,uses); // super() llama al constructor padre.
    }
    // ----------------- METODOS PUBLIC -----------------
    
    public float protect(){
        return produceEffect();
    }
    
    @Override
    public String toString(){
        return "Shield: " + super.toString();
    }
}
