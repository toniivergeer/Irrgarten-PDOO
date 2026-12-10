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

    def to_s #clase toString()
      return "Shield: #{super.to_s}"
    end            
                             
  end #class Shield

end #module Irrgarten