package org.example;

import javax.swing.*;
import java.util.*;
import static org.example.PokemonStrengthsAndWeaknessesChart.*;
import static org.example.PokemonStatsCalculator.*;
public class Option1 extends JFrame {
    private JPanel Option1;
    private JTextField Type1;
    private JTextField Type2;
    private JButton evaluateButton;
    private JLabel DSS;
    private JLabel DSW;
    private JLabel DS;
    private JLabel DW;
    private JLabel DI;
    private JLabel OS;
    private JLabel OW;
    private JLabel OU;
    private JButton goBackButton;


    public Option1(){
        setContentPane(Option1);
        setTitle("Pokemon Stats");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 320);
        setLocationRelativeTo(null);
        setVisible(true);
        evaluateButton.addActionListener(e -> {
            if (!Type1.getText().isEmpty()){ //make sure there really is a type 1
                if (pokemonTypeToInteger.containsKey(Type1.getText().toLowerCase(Locale.ROOT))){ //make sure type 1 is a type
                    HashMap<Integer, HashSet<String>> offensiveStats = new HashMap<>();
                    HashMap<Integer, HashSet<String>> defensiveStats = new HashMap<>();
                    if (Type2.getText().isEmpty()){ //only one type of pokemon.
                        offensiveStats = pokemonOffensiveStats(Type1.getText(), null);
                        defensiveStats = pokemonDefensiveStats(Type1.getText(), null);
                        DSS.setText("Defensively super strong against: N.A");
                        DSW.setText("Defensively super weak against: N.A");
                    }
                    else if (pokemonTypeToInteger.containsKey(Type2.getText().toLowerCase(Locale.ROOT))){
                        offensiveStats = pokemonOffensiveStats(Type1.getText(), Type2.getText());
                        defensiveStats = pokemonDefensiveStats(Type1.getText(), Type2.getText());
                        DSS.setText("Defensively super strong against: " + formatStringHashSet(defensiveStats.get(0)));
                        DSW.setText("Defensively super weak against: " + formatStringHashSet(defensiveStats.get(1)));
                    }
                    DS.setText("Defensively strong against: " + formatStringHashSet(defensiveStats.get(2)));
                    DW.setText("Defensively weak against: " + formatStringHashSet(defensiveStats.get(3)));
                    DI.setText("Defensively immune against: " + formatStringHashSet(defensiveStats.get(4)));
                    OS.setText("Offensively strong against: " + formatStringHashSet(offensiveStats.get(0)));
                    OW.setText("Offensively weak against: " + formatStringHashSet(offensiveStats.get(1)));
                    OU.setText("Offensively useless against: " + formatStringHashSet(offensiveStats.get(2)));
                }
            }
        });
        goBackButton.addActionListener(e->{
            dispose();
            new Main();
        });
    }
    private String formatStringHashSet(HashSet<String> set){
        if (set.isEmpty()){
            return "none.";
        }
        StringBuilder builder = new StringBuilder();
        for (String e : set){
            builder.append(e).append(", ");
        }
        return builder.toString();
    }


}
