package org.example;
import javax.swing.*;
import javax.swing.table.*;
import java.util.*;
import static org.example.PokemonStrengthsAndWeaknessesChart.*;

public class Option2 extends JFrame{
    private JPanel Option2;
    private JTable table1;
    private JButton addRowButton;
    private JButton clearButton;
    private JButton evaluateButton;
    private JLabel finalGrade;
    private JButton goBackButton;
    private DefaultTableModel model = new DefaultTableModel();

    public Option2() {
        setContentPane(Option2);
        setTitle("Pokemon Team Rater");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 300);
        setLocationRelativeTo(null);
        setVisible(true);
        createTable();
        addRowButton.addActionListener(e -> model.insertRow(0, new JTextField[3]));
        clearButton.addActionListener(e -> createTable());
        evaluateButton.addActionListener(e->{
                int pokemonNumber = model.getRowCount();
                ArrayList<ArrayList<String>> pokeTeam = new ArrayList<>();
                for (int i = 0; i < pokemonNumber; i++){
                    String name = (String) model.getValueAt(i, 0);
                    String type1 = (String) model.getValueAt(i, 1);
                    if (name!= null && type1 != null && pokemonTypeToInteger.containsKey(type1)){
                        String type2 = (String) model.getValueAt(i, 2);
                        if (type2 == null || !pokemonTypeToInteger.containsKey(type2)){
                        pokeTeam.add(new ArrayList<>(Arrays.asList(name, type1, "null")));
                        }
                        else{
                            pokeTeam.add(new ArrayList<>(Arrays.asList(name, type1, type2)));
                        }
                    }

                }
                if (!pokeTeam.isEmpty()) {
                    ArrayList<ArrayList<Integer>> scores = PokemonScorer.getScores(pokeTeam);
                    finalGrade.setText("Grade: " + PokemonScorer.teamScore(scores));
                }
        });
        goBackButton.addActionListener(e->{
            dispose();
            new Main();
        });
    }
    private void createTable(){
        model = new DefaultTableModel(new JTextField[6][3], new String[] {"Name", "Type 1", "Type 2"});
        table1.setModel(model);
    }

}
