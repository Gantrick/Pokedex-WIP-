package main;
import java.util.*;
import java.util.stream.Collectors;

public class Pokedex {
    
    private List<Pokemon> pokemons;
    
    public Pokedex() {
        this.pokemons = new ArrayList<>();
        initializeGen1();
    }

    private void initializeGen1() {
       
        pokemons.add(new Pokemon(1, "Bulbasaur", "Grass", "Poison", 45, 49, 49, 65, 65, 45));
        pokemons.add(new Pokemon(2, "Ivysaur", "Grass", "Poison", 60, 62, 63, 80, 80, 60));
        pokemons.add(new Pokemon(3, "Venusaur", "Grass", "Poison", 80, 82, 83, 100, 100, 80));
        pokemons.add(new Pokemon(4, "Charmander", "Fire", "None", 39, 52, 43, 60, 50, 65));
        pokemons.add(new Pokemon(5, "Charmeleon", "Fire", "None", 58, 64, 58, 80, 65, 80));
        pokemons.add(new Pokemon(6, "Charizard", "Fire", "Flying", 78, 84, 78, 109, 85, 100));
    }

    public Pokemon searchByName(String name) {
        return pokemons.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public Pokemon searchByNumber(int number) {
        return pokemons.stream()
                .filter(p -> p.getdexNumber() == number)
                .findFirst()
                .orElse(null);
    }

   
    public List<Pokemon> searchByType(String type) {
        return pokemons.stream()
                .filter(p -> p.getType1().equalsIgnoreCase(type) || p.getType2().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    public void displayAll() {
        pokemons.forEach(System.out::println);
    }

    public int size() {
        
        return pokemons.size();
    }
}