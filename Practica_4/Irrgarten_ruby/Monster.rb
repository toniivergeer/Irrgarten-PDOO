#encoding:utf-8

module Irrgarten
    
    # Representa un monstruo de Irrgarten
    class Monster < LabyrinthCharacter

        VOID = -1
        INITIAL_HEALTH = 5

        # ----------------- CONSTRUCTOR -----------------

        # Constructor de monstruo.
        # @param name [String] Nombre del monstruo.
        # @param intelligence [Float] Valor de inteligencia del monstruo.
        # @param strength [Float] Valor de fuerza del monstruo.
        def initialize(name,intelligence,strength)
            super(name, intelligence, strength, INITIAL_HEALTH)
            set_pos(VOID,VOID)
        end #initialize

        def copy_monster(other)
            copy(other)  
        end
        # ----------------- METODOS PUBLIC -----------------

        public 


        # Decide aleatoriamente la potencia de ataque del monstruo.
        # @return [Float] Potencia de ataque.
        def attack
            return Dice.intensity(@strength)
        end #attack

        # Defensa del monstruo ante ataque de jugador (y si muere por ello, o no).
        # @param received_attack [FLoat] Valor del ataque que recibe.
        # @return [Boolean] True si el monstruo muere. False en caso contrario.
        def defend(received_attack)
            is_dead = dead()

            if(!is_dead)
                defensive_energy = Dice.intensity(@intelligence)
                
                if(defensive_energy < received_attack)
                    got_wounded()
                    is_dead = dead()
                end #if
            end #if

            return is_dead
        end #defend

        # Redacta las estadísticas del monstruo.
        # @return [String] Cadena con el nombre, posición y atributos del monstruo.
        def to_s
            return super.to_s
        end #to_s

    end
end