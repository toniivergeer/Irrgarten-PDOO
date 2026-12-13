/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

/**
 *
 * @author Toni Verger Vallespir
 */
public abstract class LabyrinthCharacter {
    private String name;
    private float intelligence;
    private float strength;
    private float health;
    private int row;
    private int col;
    
    public LabyrinthCharacter(String name, float intelligence,
            float strength,float health){
        this.name = name;
        this.intelligence = intelligence;
        this.strength = strength;
        this.health = health;
    }
    
    public LabyrinthCharacter(LabyrinthCharacter other){
        this.name = other.name;
        this.intelligence = other.intelligence;
        this.strength = other.strength;
        this.health = other.health;
    }
    
    public boolean dead(){
        return health <= 0;
    }
    
    public int getRow(){
        return row;
    }
    
    public int getCol(){
        return col;
    }
    
    protected float getIntelligence(){
        return intelligence;
    }
    
    protected float getStrength(){
        return strength;
    }
    
    protected float getHealth(){
        return health;
    }
    
    protected String getName(){
        return name;
    }
    
    protected void setHealth(float health){
        this.health = health;
    }
    
    public void setPos(int row, int col){
        this.row = row;
        this.col = col;
    }
    
    @Override
    public String toString(){
        return name + ":\n" +
                "- Health: " + health + "\n" +
                "- Intelligence: " + intelligence + "\n" +
                "- Strength: " + strength + "\n" +
                "- (x,y): (" + getRow() + "," + getCol() + ")" + "\n";
    }
    
    protected void gotWounded(){
        this.health--;
    }
    
    // Como Player y Monster atacan, pero lo hacen de forma diferente, solamente
    // declaramos que existe el método, y que las clases hijas lo implementen.
    public abstract float attack();
    
    // Como Player y Monster se defienden, pero lo hacen de forma diferente, solamente
    // declaramos que existe el método, y que las clases hijas lo implementen.
    public abstract boolean defend(float attack);
    
}
