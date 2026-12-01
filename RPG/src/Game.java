import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

private SaveFile saveFile;
SaveFile saveFile = new SaveFile("save.txt");

public void createFile() {
    try{
        if(saveFile.createNewFile()){
            System.out.println("File created: " + saveFile.getName());
        } else {
            System.out.println("File already exists.");
        }

    }
    catch(IoException e){
       System.out.println("An error occurred.");
        e.printStackTrace();
    }
}
public class Game extends JFrame {


    private ArrayList<Character> characters;
   
    public Game() {
        setTitle("Last Chance");
        setSize(1000, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        characters = new ArrayList<Character>();

   // ai helped fit this 
        characters.add(new Gambler());
        characters.add(new Trickster());
        characters.add(new FortuneTeller());
        characters.add(new RiskTaker());


        showSelectionScreen();
        setVisible(true);
    }


    public void showSelectionScreen() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.setBackground(new Color(25, 15, 35));


        JLabel title = new JLabel("LAST CHANCE", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.WHITE);
        panel.add(title);


        JLabel subtitle = new JLabel(
            "Choose Your Character", SwingConstants.CENTER
        );
        subtitle.setForeground(Color.YELLOW);
        panel.add(subtitle);


        for (Character character : characters) {
            JButton button = new JButton(
                character.getName() + " - " + character.abilityName()
            );


            button.addActionListener(e -> {
                startGame(character);
            });


            panel.add(button);
        }


        setContentPane(panel);
        revalidate();
        repaint();
    }

// the ai fixer tool helped me with this code, it wasnt working so i asked it to help me fix it.
    public void startGame(Character character) {
        showLevel(new LevelOne(this, character));
    }

    public void advanceLevel(Character character, int completedLevel) {
        switch (completedLevel) {
            case 1:
                showLevel(new LevelTwo(this, character));
                break;
            case 2:
                showLevel(new LevelThree(this, character));
                break;
            case 3:
                showLevel(new LevelFour(this, character));
                break;
            case 4:
                showSelectionScreen();
                return;
            default:
                throw new IllegalArgumentException(
                    "Unknown completed level: " + completedLevel
                );
        }
    }

   public void writeFile(String data) {
        try {
         FileWriter = new FileWriter("saveFile");
            saveFile.write(data);
            if(win){
                writer.write("You won the game! \n");
                SYSTEM.out.println("You won the game! \n");
            };
    }

    public String readFile() {
        try {
            return saveFile.read();
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
            return null;
        }
   }

    private void showLevel(GameLevel level) {
        setContentPane(level);
        revalidate();
        repaint();


        SwingUtilities.invokeLater(() -> level.requestFocusInWindow());
    }
}
