/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

import java.util.ArrayList;
import java.util.Collections; // para el método shuffle (barajar)
     
/**
 *
 * @author Toni Verger Vallespir
 */
public abstract class CardDeck<T extends CombatElement> {
    private ArrayList<T> cardDeck;
    
    public CardDeck(){
        this.cardDeck = new ArrayList<>();
    }
    
    public T nextCard(){
        if(cardDeck.isEmpty()){
            addCards();
            Collections.shuffle(cardDeck);
        }
        
        return cardDeck.remove(0);
    }
    
    protected void addCard(T card){
        this.cardDeck.add(card);
    }
    
    protected abstract void addCards();
   
}
