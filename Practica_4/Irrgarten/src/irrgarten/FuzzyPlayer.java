/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

import java.util.ArrayList;

/**
 *
 * @author Toni Verger Vallespir
 */
public class FuzzyPlayer extends Player{
    
    public FuzzyPlayer(Player other){
        super(other);
    }
    
    @Override
    public Directions move(Directions direction,
        ArrayList<Directions> validMoves){

        Directions preferred = super.move(direction, validMoves);

        return Dice.nextStep(preferred, validMoves, super.getIntelligence());
       
    }
    
    @Override
    public float attack(){
        return Dice.intensity(super.getStrength()) + super.sumWeapons();
    }
    
    @Override
    protected float defensiveEnergy(){
        return Dice.intensity(super.getIntelligence()) + super.sumShields();
    }
    
    @Override
    public String toString(){
        return "Fuzzy: " + super.toString();
    }
    
    
    
}
