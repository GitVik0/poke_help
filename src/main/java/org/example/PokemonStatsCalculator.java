package org.example;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import static org.example.PokemonStrengthsAndWeaknessesChart.pokemonTypeToInteger;
import static org.example.PokemonStrengthsAndWeaknessesChart.typeStrengths;

public class PokemonStatsCalculator {
    public static HashMap<Integer, HashSet<String>> pokemonDefensiveStats(String type1, String type2){
        HashSet<String> strengths = new HashSet<>();
        HashSet<String> weaknesses = new HashSet<>();
        HashSet<String> immunities = new HashSet<>();

        for (int opposingType = 0; opposingType < typeStrengths.size(); opposingType++){
            Integer opposingTypeEffectOnType1 = typeStrengths.get(opposingType).get(pokemonTypeToInteger.get(type1));
            if (opposingTypeEffectOnType1 == null){
                continue;
            }
            if (opposingTypeEffectOnType1 == 0){
                immunities.add(pokemonTypeToInteger.inverse().get(opposingType));
            }
            if (opposingTypeEffectOnType1 == 1) {
                strengths.add(pokemonTypeToInteger.inverse().get(opposingType));
            }
            if (opposingTypeEffectOnType1 == 2){
                weaknesses.add(pokemonTypeToInteger.inverse().get(opposingType));
            }
        }
        if (type2 != null){
            HashSet<String> dualStrengths = new HashSet<>();
            HashSet<String> dualWeaknesses = new HashSet<>();

            for (int opposingType = 0; opposingType<typeStrengths.size(); opposingType++){
                Integer opposingTypeEffectOnType2 = typeStrengths.get(opposingType).get(pokemonTypeToInteger.get(type2));
                if (opposingTypeEffectOnType2 == null){
                    continue;
                }
                String opposingTypeString = pokemonTypeToInteger.inverse().get(opposingType);
                if (opposingTypeEffectOnType2 == 0){ //pokemon is automatically immune
                    //if it already has a strength or weakness
                    strengths.remove(opposingTypeString);
                    weaknesses.remove(opposingTypeString);
                    immunities.add(opposingTypeString);
                }
                if (immunities.contains(opposingTypeString)){ //makes sure it isnt already immune
                    continue;
                }
                if (opposingTypeEffectOnType2 == 1){ //either cancels out, or is a dual strength
                    if (weaknesses.contains(opposingTypeString)){ //Cancels out
                        weaknesses.remove(opposingTypeString);
                        continue;
                    }
                    if (strengths.contains(opposingTypeString)){
                        strengths.remove(opposingTypeString);
                        dualStrengths.add(opposingTypeString);
                        continue;
                    }
                    strengths.add(opposingTypeString);
                }
                if (opposingTypeEffectOnType2 == 2){ //either cancels out, or is a dual weakness
                    if (strengths.contains(opposingTypeString)){
                        strengths.remove(opposingTypeString);
                        continue;
                    }
                    if (weaknesses.contains(opposingTypeString)){
                        weaknesses.remove(opposingTypeString);
                        dualWeaknesses.add(opposingTypeString);
                        continue;
                    }
                    weaknesses.add(opposingTypeString);
                }
            }
            return new HashMap<>(Map.of(0, dualStrengths, 1, dualWeaknesses, 2, strengths, 3, weaknesses, 4, immunities));
        }
        return new HashMap<>(Map.of(2, strengths, 3, weaknesses, 4, immunities));
    }
    public static HashMap<Integer, HashSet<String>> pokemonOffensiveStats(String type1, String type2){
        HashMap<Integer, Integer> givenType1Strengths = typeStrengths.get(pokemonTypeToInteger.get(type1));
        HashSet<String> weaknesses = new HashSet<>();
        HashSet<String> strengths = new HashSet<>();
        HashSet<String> immunities = new HashSet<>();
        for (Integer key: givenType1Strengths.keySet()){
            int value = givenType1Strengths.get(key);
            String effectsOfType1 = pokemonTypeToInteger.inverse().get(key);
            if (value == 0){
                immunities.add(effectsOfType1);
            }
            if (value == 1){
                weaknesses.add(effectsOfType1);
            }
            if (value == 2){
                strengths.add(effectsOfType1);
            }
        }
        if (type2 != null){
            HashMap<Integer, Integer> givenType2Strengths = typeStrengths.get(pokemonTypeToInteger.get(type2));
            for (Integer key: givenType2Strengths.keySet()){
                int value = givenType2Strengths.get(key);
                String effectsOfType2 = pokemonTypeToInteger.inverse().get(key);
                if (value == 0){
                    immunities.add(effectsOfType2);
                }
                if (value == 1){
                    weaknesses.add(effectsOfType2);
                }
                if (value == 2){
                    strengths.add(effectsOfType2);
                }
            }
        }
        return new HashMap<>(Map.of(0, strengths, 1, weaknesses, 2, immunities));
    }
}
