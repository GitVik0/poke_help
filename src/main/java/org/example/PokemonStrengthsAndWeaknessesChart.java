
package org.example;

import com.google.common.collect.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class PokemonStrengthsAndWeaknessesChart {

        public static BiMap<String, Integer> pokemonTypeToInteger = HashBiMap.create();

        public static ArrayList<HashMap<Integer, Integer>> typeStrengths = new ArrayList<>();
        public static void initializePokemonTypeToInteger(){
            pokemonTypeToInteger.put("normal", 0);
            pokemonTypeToInteger.put("fire", 1);
            pokemonTypeToInteger.put("water", 2);
            pokemonTypeToInteger.put("grass", 3);
            pokemonTypeToInteger.put("electric", 4);
            pokemonTypeToInteger.put("ice", 5);
            pokemonTypeToInteger.put("fighting", 6);
            pokemonTypeToInteger.put("poison", 7);
            pokemonTypeToInteger.put("ground", 8);
            pokemonTypeToInteger.put("flying", 9);
            pokemonTypeToInteger.put("psychic", 10);
            pokemonTypeToInteger.put("bug", 11);
            pokemonTypeToInteger.put("rock", 12);
            pokemonTypeToInteger.put("ghost", 13);
            pokemonTypeToInteger.put("dragon", 14);
            pokemonTypeToInteger.put("dark", 15);
            pokemonTypeToInteger.put("steel", 16);
            pokemonTypeToInteger.put("fairy", 17);
        }

        public static void initializeTypeStrengths(){ //0 is no effect, 1 is half effect, 2 is twice effect. key of the hashmap indicates defensive type.
            //in essence, typeStrength is as so
            //{0 (normal) -> {[12, 1] (rock, half-effective)...}, for example
            typeStrengths.add(0, new HashMap<>(Map.of(12,1, 13, 0, 16, 1)));
            typeStrengths.add(1, new HashMap<>(Map.of(1,1, 2, 1, 3, 2, 5, 2, 11, 2, 12, 1,14, 1,16, 2)));
            typeStrengths.add(2, new HashMap<>(Map.of(1,2, 2, 1,3, 1, 8, 2,12, 2,14, 1)));
            typeStrengths.add(3, new HashMap<>(Map.of(1,1,2, 2,3, 1,7, 1,8, 2,9, 1,11, 1,12, 2,14, 1,16, 1)));
            typeStrengths.add(4, new HashMap<>(Map.of(2,2,3, 1,4, 1,8, 0,9, 2,14, 1)));
            typeStrengths.add(5, new HashMap<>(Map.of(1,1,2, 1,3, 2,5, 1,8, 2,9, 2,14, 2,16, 1)));
            typeStrengths.add(6, new HashMap<>(Map.ofEntries(Map.entry(0, 2), Map.entry(5, 2), Map.entry(7, 1), Map.entry(9, 1), Map.entry(10, 1), Map.entry(11, 1), Map.entry(12, 2), Map.entry(13, 0), Map.entry(15, 2), Map.entry(16, 2), Map.entry(17, 1))));
            typeStrengths.add(7, new HashMap<>(Map.of(3,2,7, 1,8, 1,12, 1,13, 1,16, 0,17, 2)));
            typeStrengths.add(8, new HashMap<>(Map.of(1,2,3, 1,4, 2,7, 2,9, 0,11, 1,12, 2,16, 2)));
            typeStrengths.add(9, new HashMap<>(Map.of(3,2,4, 1,6, 2,11, 2,12, 1,16, 1)));
            typeStrengths.add(10, new HashMap<>(Map.of(6, 2,7, 2,10, 1,15, 0,16, 1)));
            typeStrengths.add(11, new HashMap<>(Map.of(1, 1,3, 2,6, 1,7, 1,9, 1,10, 2,13, 1,15, 2,16, 1,17, 1)));
            typeStrengths.add(12, new HashMap<>(Map.of(1, 2,5, 2,6, 1,8, 1,9, 2,11, 2,16, 1)));
            typeStrengths.add(13, new HashMap<>(Map.of(0, 0,10, 2,13, 2,15, 1)));
            typeStrengths.add(14, new HashMap<>(Map.of(14, 2,16, 1,17, 0)));
            typeStrengths.add(15, new HashMap<>(Map.of(6, 1,10, 2,13, 2,15, 1,17, 1)));
            typeStrengths.add(16, new HashMap<>(Map.of(1, 1,2, 1,4, 1,5, 2,12, 2,16, 1,17, 2)));
            typeStrengths.add(17, new HashMap<>(Map.of(1, 1,6, 2,7, 1,14, 2,15, 2,16, 1)));

        }

    }

