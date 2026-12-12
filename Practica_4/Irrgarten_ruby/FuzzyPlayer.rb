#encoding:utf-8

module Irrgarten

  class FuzzyPlayer < Player
    def initialize(other)
      super(other)
    end

    def move(direction, valid_moves)
      preferred = super(direction, valid_moves)

      return Dice.next_step(preferred, valid_moves, get_intelligence)

    end

    def attack
      return Dice.intensity(get_strength) + sum_weapons
    end

    def defensive_energy
      return Dice.intensity(get_intelligence) + sum_shields
    end

    def to_s
      return "Fuzzy #{super}"
    end

  end
end