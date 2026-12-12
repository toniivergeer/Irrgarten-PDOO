/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

import java.util.ArrayList;
import java.util.Iterator;

/**
 *
 * @author Toni Verger Vallespir
 */
public class Player extends LabyrinthCharacter{
    
    // ----------------- DECLARACION VARIABLES -----------------
    
    private static final int MAX_WEAPONS = 2;
    private static final int MAX_SHIELDS = 3;
    private static final int INITIAL_HEALTH = 10;
    private static final int HITS2LOSE = 3;
    private static final int VOID = -1;
    private final char number;
    private int consecutiveHits; //no añadimos final porque va a cambiar.
    private final ArrayList<Weapon> weapons;
    private final ArrayList<Shield> shields;
    private WeaponCardDeck weaponCardDeck;
    private ShieldCardDeck shieldCardDeck;
    
    // ----------------- CONSTRUCTOR -----------------
    
    /**
     * @brief Constructor de jugador.
     * @param number Número del jugador.
     * @param intelligence Valor de inteligencia del jugador.
     * @param strength Valor de fuerza del jugador.
     */
    public Player(char number, float intelligence, float strength){
        
        super("Player #" + number,
                intelligence,
                strength,
                INITIAL_HEALTH);
        
        this.number = number; // Guardamos el number, por si acaso.
        this.consecutiveHits = 0;
        
        super.setPos(VOID, VOID); 
     
        this.weapons = new ArrayList<>(); //declaramos como listas vacías.
        this.shields = new ArrayList<>(); //declaramos como listas vacías.
        
        this.weaponCardDeck = new WeaponCardDeck();
        this.shieldCardDeck = new ShieldCardDeck();
    }
    
    public Player(Player other){
        super(other);
        this.number = other.number;
        this.consecutiveHits = other.consecutiveHits;
        super.setPos(other.getRow(), other.getCol());
        this.weapons = new ArrayList<>(other.weapons);
        this.shields = new ArrayList<>(other.shields);
        
        this.weaponCardDeck = other.weaponCardDeck;
        this.shieldCardDeck = other.shieldCardDeck;
        
    }
    
    // ----------------- METODOS PUBLIC -----------------
    
    /**
     * @brief Revive al jugador, reestableciendo su salud y vaciando su arsenal
     * de armas y escudos. Reestablece los golpes consecutivos.
     */
    public void resurrect(){
        super.setHealth(INITIAL_HEALTH);
        this.weapons.clear(); //vaciar listas en Java
        this.shields.clear(); //vaciar listas en Java
        this.resetHits(); 
    }
    
    /**
     * @brief Consultor.
     * @return Número del jugador.
     */
    public char getNumber(){
        return number;
    }
    
    /**
     * @brief Mueve al jugador en una dirección, consultando si está entre las válidas.
     * @param direction Dirección en la que se quieren mover.
     * @param validMoves Array de direcciones válidas en las que se puede mover.
     * @return Dirección en la que se mueve.
     */
    public Directions move(Directions direction,
            ArrayList<Directions> validMoves){
        
        int size = validMoves.size();
        boolean contained = validMoves.contains(direction);
        if((size > 0) && (!contained)){
               return validMoves.get(0);
        }
        
        return direction;
    }
    
    /**
     * @brief Calcula la potencia de ataque total del jugador, obtenido de su
     * fuerza junto con la de todas sus armas.
     * @return Potencia de ataque total.
     */
    
    @Override // Es un método abstracto de la clase padre, implementado en el hijo.
    public float attack(){
        return getStrength() + sumWeapons();
    }
    
    /**
     * @brief Defensa del jugador. 
     * @param receivedAttack valor del ataque que recibe el jugador.
     * @return True si el jugador pierde, false en caso contrario.
     */
    @Override // Es un método abstracto de la clase padre, implementado en el hijo.
    public boolean defend(float receivedAttack){ 
        return manageHit(receivedAttack);
    }
    
    /**
     * @brief Entrega las recompensas de armas, escudos y salud al jugador.
     */
    public void receiveReward(){ 
        int wReward, sReward;
        
        wReward = Dice.weaponsReward();
        sReward = Dice.shieldsReward();
        
        for(int i = 1; i <= wReward; ++i){
            Weapon wnew = weaponCardDeck.nextCard();
            receiveWeapon(wnew);
        }
        
        for(int i = 1; i <= sReward; ++i){
            Shield snew = shieldCardDeck.nextCard();
            receiveShield(snew);
        }
        
        int extraHealth = Dice.healthReward();
        
        super.setHealth(super.getHealth() + extraHealth);
        
        
    }
    
    @Override
    public String toString(){
        return super.toString() + "-ConsecutiveHits: " + consecutiveHits + "\n";
    }
    
    // ----------------- METODOS PROTECTED ---------------
    
    /**
     * @brief Calcula la potencia de ataque de todas sus armas.
     * @return Sumatoria del daño de todas las armas.
     */
    protected float sumWeapons(){
        float sumW = 0.0f;
        
        for(Weapon w: weapons){ //recorremos toda la lista
            sumW += w.attack();
        }
        
        return sumW;
    }
    
    /**
     * @brief Calcula la protección de todos los escudos del jugador.
     * @return Sumatoria de los escudos.
     */
    protected float sumShields(){
        float sumS = 0.0f;
        
        for(Shield s: shields){
            sumS += s.protect();
        }
        
        return sumS;
    }
    
    /**
     * @brief Calcula la energía defensiva del jugador, basado en su nivel de
     * inteligencia y la suma de sus escudos.
     * @return Energía defensiva del jugador total.
     */
    protected float defensiveEnergy(){
        return getIntelligence() + sumShields();
    }
    
    // ----------------- METODOS PRIVATE -----------------
    
    /**
     * @brief Recibe un arma y la añade a la colección si hay espacio.
     * @post Se actualiza el arsenal, descartando las que cumplan la condición.
     * @param w Arma a recibir.
     */
    private void receiveWeapon(Weapon w){ 
        Iterator<Weapon> it = weapons.iterator();
        
        while(it.hasNext()){
            Weapon wi = it.next();
            
            if(wi.discard()){
                it.remove();
            }
            
        }
        
        if(weapons.size() < MAX_WEAPONS){
            weapons.add(w);
        }
    }
    
    /**
     * @brief Recibe un escudo y lo añade al arsenal si hay espacio.
     * @post Se actualiza el arsenal, descartando los que cumplan la condición.
     * @param s Escudo a recibir.
     */
    private void receiveShield(Shield s){ 
        Iterator<Shield> it = shields.iterator();
        
        while(it.hasNext()){
            Shield si = it.next();
            
            if(si.discard()){
                it.remove();
            }
            
        }
        
        if(shields.size() < MAX_SHIELDS){
            shields.add(s);
        }
    }
    
    /**
     * @brief Crea una nueva arma, inicializando aleatoriamente su poder de
     * ataque y sus usos restantes.
     * @return Arma inicializada.
     */
    private Weapon newWeapon(){
        
        Weapon w = new Weapon(Dice.weaponPower(),
                Dice.usesLeft());
            
        return w;
        /*Este metodo se usa dentro de receiveWeapon(),
        que se encargará de comprobar si weapons < MAX_WEAPONS
        */
    }
    
    /**
     * @brief Crea un nuevo escudo, inicializando aleatoriamente su poder de
     * protección y sus usos restantes.
     * @return Escudo inicializado.
     */
    private Shield newShield(){
        
        Shield s = new Shield(Dice.shieldPower(), 
                Dice.usesLeft());
        
        return s;
        /*Este metodo se usa dentro de receiveShield(),
        que se encargará de comprobar si shields < MAX_SHIELDS
        */
    }
    
    
    /**
     * @brief Gestiona el golpe recibido al jugador, y si éste pierde o no.
     * @param receivedAttack Valor de ataque recibido al jugador.
     * @return True si el jugador pierde, false en caso contrario.
     */
    private boolean manageHit(float receivedAttack){ 
        boolean lose;
        float defense = defensiveEnergy();
        
        if(defense < receivedAttack){
            super.gotWounded();
            incConsecutiveHits();
        }
        else{
            resetHits();
        }
        
        if((consecutiveHits == HITS2LOSE) || (dead())){
            resetHits();
            lose = true;
        }
        else{
            lose = false;
        }
        
        return lose;
    }
    
    /**
     * @brief Reestablece los golpes consecutivos a cero.
     */
    private void resetHits(){
        consecutiveHits = 0;
    }
    
    /**
     * @brief Incrementa en una unidad los golpes consecutivos.
     */
    private void incConsecutiveHits(){
        consecutiveHits++;
    }
}
