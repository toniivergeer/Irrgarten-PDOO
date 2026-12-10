#encoding:utf-8

module Irrgarten

  class Weapon < CombatElement

    def initialize(power,uses)
      super(power,uses)
    end 

    def attack
      return produce_effect
    end

    def to_s #clase toString()
      return "Weapon: #{super.to_s}"
    end           

  end #class Weapon

end #module Irrgarten