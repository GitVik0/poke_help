package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import static org.example.PokemonStrengthsAndWeaknessesChart.*;

public class PokemonScorer {
    public static  String teamScore(ArrayList<ArrayList<Integer>> scores){
        int teamLacks = 0;
        for (int i = 0; i < scores.get(0).size(); i++){
            for (int j = 0; j < scores.size(); j++){
                if (scores.get(j).get(i) > 0){
                    break;
                }
                if (j == scores.size()-1){
                    teamLacks++;
                }
            }
        }
        return switch (teamLacks) {
            case 0 -> "A+";
            case 1 -> "A";
            case 2 -> "A-";
            case 3 -> "B+";
            case 4 -> "B";
            case 5 -> "B-";
            case 6 -> "C+";
            case 7 -> "C";
            case 8 -> "C-";
            case 9 -> "D+";
            case 10 -> "D";
            case 11 -> "D-";
            default -> "F";
        };
    }
    public static ArrayList<ArrayList<Integer>> getScores(ArrayList<ArrayList<String>> pokeTeam){
        ArrayList<ArrayList<Integer>> scores = new ArrayList<>();
        for (int i = 0; i < pokeTeam.size(); i++) {
            String type1 = pokeTeam.get(i).get(1);
            String type2 = pokeTeam.get(i).get(2);
            if (type2.equals("null")) {
                scores.add(i, scorePokemon(null, PokemonStatsCalculator.pokemonOffensiveStats(type1, null), PokemonStatsCalculator.pokemonDefensiveStats(type1, null)));
            } else {
                scores.add(i, scorePokemon(type2, PokemonStatsCalculator.pokemonOffensiveStats(type1, type2), PokemonStatsCalculator.pokemonDefensiveStats(type1, type2)));
            }
        }
        return scores;
    }
    public static ArrayList<Integer> scorePokemon (String type2, HashMap<Integer, HashSet<String>> pokeOffensiveStats, HashMap<Integer, HashSet<String>> pokeDefensiveStats){
        ArrayList<Integer> pokemonTypeRatings = new ArrayList<>();
        for (int i = 0; i < 18; i++){
            int score = 0;
            String currentType = pokemonTypeToInteger.inverse().get(i);
            if (pokeOffensiveStats.get(0).contains(currentType)){  //str
                score += 4;
            }
            if (pokeOffensiveStats.get(1).contains(currentType)){ //w
                score -= 1;
            }
            if (pokeOffensiveStats.get(2).contains(currentType)){ //imm
                score -= 4;
            }
            if (type2 != null && pokeDefensiveStats.get(0).contains(currentType)){ //doubledefense
                score += 6;
            }
            if (type2 != null && pokeDefensiveStats.get(1).contains(currentType)){ //dw
                score -= 6;
            }
            if (pokeDefensiveStats.get(2).contains(currentType)){ //strength
                score += 5;
            }
            if (pokeDefensiveStats.get(3).contains(currentType)){ //weak
                score -= 5;
            }
            if (pokeDefensiveStats.get(4).contains(currentType)) //immune
            {
                score += 7;
            }
            pokemonTypeRatings.add(score);
        }
        return pokemonTypeRatings;
    }
    public static HashMap<Integer, Integer> firstAndSecondBestPokemonForType(ArrayList<Integer> scores) {
        ArrayList<Integer> sortedScores = new ArrayList<>(scores);
        sortedScores.sort(Comparator.reverseOrder());
        Integer highestScore = sortedScores.get(0);
        Integer secondScore = -11;
        for (int i = 1; i < sortedScores.size(); i++) {
            if (sortedScores.get(i) != highestScore) {
                secondScore = sortedScores.get(i);
                break;
            }
        }
        HashMap<Integer, Integer> returnable = new HashMap<>();
        returnable.put(-1, highestScore);
        returnable.put(-2, secondScore);
        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i) == highestScore) {
                returnable.put(i, highestScore);
            }
            if (scores.get(i) == secondScore) {
                returnable.put(i, secondScore);
            }
        }
        return returnable;
    }

}
