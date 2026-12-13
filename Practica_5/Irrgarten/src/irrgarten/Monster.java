/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

/**
 *
 * @author Toni Verger Vallespir
 */
public class Monster extends LabyrinthCharacter {
    
    // ----------------- DECLARACION VARIABLES -----------------
    
    private static final int VOID = -1;
    private static final int INITIAL_HEALTH = 5;
    
    // ----------------- CONSTRUCTOR -----------------
    
    /**
    * @brief Constructor de monstruo con el nombre, la inteligencia y la fuerza 
    * indicados. Inicializa la salud con el valor inicial y establece su posición 
    * como no asignada.
    *
    * @param name Nombre del monstruo.
    * @param intelligence Nivel de inteligencia del monstruo.
    * @param strength Nivel de fuerza del monstruo.
    */
    public Monster(String name, float intelligence,
            float strength){
        
        super(name, intelligence, strength, INITIAL_HEALTH);
        
        super.setPos(VOID, VOID);
     
    }
    
    // ----------------- METODOS PUBLIC -----------------
    
    
    
    /**
     * @brief Decide aleatoriamente la potencia de ataque del monstruo.
     * @return Potencia de ataque.
     */
    @Override // Es un método abstracto de la clase padre, implementado en el hijo.
    public float attack(){
        return (Dice.intensity(getStrength()));
    }
    
    /**
     * @brief Defensa del monstruo ante el ataque, y si muere por ello o no.
     * @param receivedAttack Valor de ataque recibido al monstruo.
     * @return True si el monstruo ha muerto. False en caso contrario.
     */
    @Override // Es un método abstracto de la clase padre, implementado en el hijo.
    public boolean defend(float receivedAttack){
        boolean isDead = dead();
        
        if(!isDead){
            float defensiveEnergy = Dice.intensity(getIntelligence());
            
            if(defensiveEnergy < receivedAttack){
                gotWounded();
                isDead = dead();
            }
        }
        
        return isDead;
    }
}

