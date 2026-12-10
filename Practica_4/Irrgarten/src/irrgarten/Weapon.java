/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

/**
 *
 * @author Toni Verger Vallespir
 */
public class Weapon extends CombatElement {
    
    // ----------------- DECLARACION VARIABLES -----------------
    
    // Las hereda de la clase padre.
    
    // ----------------- CONSTRUCTOR -----------------
    
    public Weapon(float power, int uses){
        super(power,uses); // super() llama al constructor padre.
    }
    // ----------------- METODOS PUBLIC -----------------
    
    public float attack(){
        return produceEffect();
    }
    
    @Override
    public String toString(){
        return "Weapon: " + super.toString();
    }
}