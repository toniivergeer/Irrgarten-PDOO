#encoding: utf-8

module Irrgarten
  
  class Shield < CombatElement

    # ----------------- CONSTRUCTOR -----------------

    def initialize(protection,uses)
      super(protection,uses)
    end 

    #Como estos métodos no son de clase, no se puede usar self. para invocarlos, 
    #sino que hay que invocarlos directamente
    def protect
      return produce_effect
    end #protect

    def to_s #clase to_string()
      return "Shield: #{super}" #ponemos super directamente si el nombre del hijo coincide con el padre
    end            
                             
  end #class Shield

end #module Irrgarten