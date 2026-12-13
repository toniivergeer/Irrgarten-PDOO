/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

/**
 *
 * @author Toni Verger Vallespir
 */
public class WeaponCardDeck extends CardDeck<Weapon> {
    public WeaponCardDeck(){
        super();
    }
    
    @Override
    public void addCards(){
        addCard(new Weapon(2,3));
        addCard(new Weapon(3,5));
        addCard(new Weapon(1,1));
        addCard(new Weapon(9,9));
    }
}

