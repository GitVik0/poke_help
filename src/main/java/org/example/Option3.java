package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;

import static org.example.PokemonStrengthsAndWeaknessesChart.*;

public class Option3 extends JFrame{
    private JPanel Option3;
    private JTable pokemonTeamTable;
    private JTable pokemonForTypeTable;
    private JButton addRowAboveButton;
    private JButton clearButton;
    private JButton evaluateButton;
    private JButton goBackButton;
    private DefaultTableModel pokemonTeamModel = new DefaultTableModel();
    private DefaultTableModel pokemonForTypeModel = new DefaultTableModel();

    public Option3() {
        setContentPane(Option3);
        setTitle("Best Pokemon For Each Type");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 570);
        setLocationRelativeTo(null);
        setVisible(true);
        createPokemonForTypeTable();
        createPokemonTeamTable();
        addRowAboveButton.addActionListener(e -> pokemonTeamModel.insertRow(0, new JTextField[3]));
        clearButton.addActionListener(e -> createPokemonTeamTable());
        evaluateButton.addActionListener(e -> {
            int pokemonNumber = pokemonTeamModel.getRowCount();
            ArrayList<ArrayList<String>> pokeTeam = new ArrayList<>();
            for (int i = 0; i < pokemonNumber; i++) { //its just collecting information about the pokemon team
                String name = (String) pokemonTeamModel.getValueAt(i, 0);
                String type1 = (String) pokemonTeamModel.getValueAt(i, 1);
                if (name != null && type1 != null && pokemonTypeToInteger.containsKey(type1)) {
                    String type2 = (String) pokemonTeamModel.getValueAt(i, 2);
                    if (type2 == null || !pokemonTypeToInteger.containsKey(type2)) {
                        pokeTeam.add(new ArrayList<>(Arrays.asList(name, type1, "null")));
                    } else {
                        pokeTeam.add(new ArrayList<>(Arrays.asList(name, type1, type2)));
                    }
                }
            }
            if (!pokeTeam.isEmpty()) {
                ArrayList<ArrayList<Integer>> scores = PokemonScorer.getScores(pokeTeam); //compiles the scores: each array is a pokemon, then for each pokemon there are eighteen scores for each type
                for (int i = 0; i < 18; i++) {
                    HashMap<Integer, Integer> bestPokemon = PokemonScorer.firstAndSecondBestPokemonForType(formatScores(scores, i)); //format scores formats the arraylist into one of eighteen types, where each type has six pokemon's scores
                    putBestPokemonAndScoresInPokemonForTypeTable(i, bestPokemon, pokeTeam);
                }
            }
        });
        goBackButton.addActionListener(e-> {
            dispose();
            new Main();
        });
    }
    private void createPokemonTeamTable(){
        pokemonTeamModel = new DefaultTableModel(new JTextField[6][3], new String[] {"Name", "Type 1", "Type 2"});
        pokemonTeamTable.setModel(pokemonTeamModel);
    }
    private void createPokemonForTypeTable(){
        pokemonForTypeModel = new DefaultTableModel(new String[18][5], new String[]{"Type", "Best Pokemon", "Score", "Second Best Pokemon", "Score"});
        for (int i = 0; i < 18; i++){
            pokemonForTypeModel.setValueAt(pokemonTypeToInteger.inverse().get(i), i, 0);
        }
        pokemonForTypeTable.setModel(pokemonForTypeModel);
        TableColumnModel columnModel = pokemonForTypeTable.getColumnModel();
        pokemonForTypeTable.setColumnModel(columnModel);
        columnModel.getColumn(0).setPreferredWidth(65);
        columnModel.getColumn(1).setPreferredWidth(300);
        columnModel.getColumn(2).setPreferredWidth(50);
        columnModel.getColumn(3).setPreferredWidth(300);
        columnModel.getColumn(4).setPreferredWidth(50);

        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setHorizontalAlignment(JLabel.CENTER);
        columnModel.getColumn(0).setCellRenderer(cellRenderer);
    }
    private ArrayList<Integer> formatScores(ArrayList<ArrayList<Integer>> scores, int type) { //
        ArrayList<Integer> returnable = new ArrayList<>();
        for (ArrayList<Integer> score : scores) {
            returnable.add(score.get(type));
        }
        return returnable;
    }
   private void putBestPokemonAndScoresInPokemonForTypeTable (int row, HashMap<Integer, Integer> bestPokemon, ArrayList<ArrayList<String>> pokeTeam) {
        System.out.println();
        Integer bestScore = bestPokemon.get(-1); //the best pokemon is -1
        Integer secondScore = bestPokemon.get(-2); //the second best is -2
        StringBuilder pokemon1 = new StringBuilder();
        for (Integer pokemon : bestPokemon.keySet()){
            if (pokemon == -1 || pokemon == -2){
                continue;
            }
            if (Objects.equals(bestPokemon.get(pokemon), bestScore)){
                pokemon1.append(pokeTeam.get(pokemon).get(0)).append(", "); //.get(0) is the pokemon's name.
            }
        }
        pokemonForTypeModel.setValueAt(pokemon1.toString(), row, 1);
        pokemonForTypeModel.setValueAt(bestScore.toString(), row, 2);

        StringBuilder pokemon2 = new StringBuilder();
        for (Integer pokemon : bestPokemon.keySet()){
            if (pokemon == -1 || pokemon == -2){
                continue;
            }
            if (Objects.equals(bestPokemon.get(pokemon), secondScore)){
                pokemon2.append(pokeTeam.get(pokemon).get(0)).append(", ");
            }
        }
        pokemonForTypeModel.setValueAt(pokemon2.toString(), row, 3);
        pokemonForTypeModel.setValueAt(secondScore.toString(), row, 4);
    }
}
