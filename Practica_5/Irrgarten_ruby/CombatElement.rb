#encoding:utf-8

module Irrgarten

  class CombatElement

    def initialize(effect,uses)
      @effect = effect
      @uses = uses
    end 

    def produce_effect
      salida = @effect
      
      if(@uses > 0)then
        @uses -= 1 #equivalente a @uses = @uses - 1
      else
        salida = 0
      end

      return salida
    end

    def discard
      return Dice.discard_element(@uses)
    end

    def to_s #clase toString()
      "[p: #{@effect}, u: #{@uses}]"
    end  
                                       
  end #class CombatElement

end #module Irrgarten