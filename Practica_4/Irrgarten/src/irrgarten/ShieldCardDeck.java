/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

/**
 *
 * @author Toni Verger Vallespir
 */
public class ShieldCardDeck extends CardDeck<Shield> {
    public ShieldCardDeck(){
        super();
    }
    
    @Override
    public void addCards(){
        addCard(new Shield(2,3));
        addCard(new Shield(3,5));
        addCard(new Shield(1,1));
        addCard(new Shield(9,9));
    }
}

