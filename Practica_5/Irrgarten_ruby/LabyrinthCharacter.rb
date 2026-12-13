#encoding:utf-8

module Irrgarten
    
  class LabyrinthCharacter
        
    def initialize(name, intelligence, strength, health)
      @name = name
      @intelligence = intelligence
      @strength = strength
      @health = health
    end

    def copy(other)
      @name = other.name
      @intelligence = other.intelligence
      @strength = other.strength
      @health = other.health
    end

    def dead
      return @health <= 0
    end

    def get_row
      return @row
    end

    def get_col
      return @col
    end

    def get_intelligence
      return @intelligence
    end

    def get_strength
      return @strength
    end

    def get_health
      return @health
    end

    def get_name
      return @name
    end

    def to_s
    return "#{@name}: \n \
    - Health: #{@health} \n \
    - Intelligence: #{@intelligence} \n \
    - Strength: #{@strength} \n \
    - Pos (x,y): (#{@row},#{@col}) \n"
    end

    protected

    attr_reader :name, :intelligence, :strength, :health

    def set_health(health)
      @health = health
    end

    def set_pos(row,col)
      @row = row
      @col = col
    end

    def got_wounded
      @health -= 1
    end

    # MÉTODOS QUE DEBEN IMPLEMENTAR LAS CLASES HIJAS:
    
    def attack
      raise NotImplementedError
    end

    def defend(received_attack)
      raise NotImplementedError
    end

  end #end class

end #end module