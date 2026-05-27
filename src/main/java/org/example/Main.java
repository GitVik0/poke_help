package org.example;
import javax.swing.*;
import static org.example.PokemonStrengthsAndWeaknessesChart.*;
public class Main extends JFrame {
    private JButton calculateMyPokemonSButton;
    private JButton rateMyTeamButton;
    private JButton pickTheBestPokemonButton;
    private JPanel MainPage;


    public static void main(String[] args)
    {
        new Main();
    }
    public Main (){
        initializeTypeStrengths();
        initializePokemonTypeToInteger();
        setContentPane(MainPage);
        setTitle("Main Page");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 220);
        setLocationRelativeTo(null);
        setVisible(true);
        calculateMyPokemonSButton.addActionListener(e -> {
            dispose();
            new Option1();
        });
        rateMyTeamButton.addActionListener(e->{
            dispose();
            new Option2();
        });
        pickTheBestPokemonButton.addActionListener(e->{
            dispose();
            new Option3();
        });
    }
}