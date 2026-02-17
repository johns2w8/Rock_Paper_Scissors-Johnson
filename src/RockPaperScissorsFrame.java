import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class RockPaperScissorsFrame extends JFrame
{
    ImageIcon rock = new ImageIcon("src/RockIcon.png");
    ImageIcon paper = new ImageIcon("src/PaperIcon.png");
    ImageIcon scissors = new ImageIcon("src/ScissorIcon.png");
    ImageIcon exit = new ImageIcon("src/ExitIcon.jpg");
    JButton rockButton, paperButton, scissorsButton, quitButton;
    JPanel titlePanel, buttonPanel, statPanel, resultsPanel;
    JTextField playWinTF, compWinTF, tieWinTF;
    JTextArea resultsTA;
    JScrollPane resultsScroll;


    //keeping track of player's choice
    int playRock = 0;
    int playPaper = 0;
    int playScissor = 0;

    //keeping track of computer's choice
    int compRock = 0;
    int compPaper = 0;
    int compScissor = 0;

    //keeping track of wins
    int playWins = 0;
    int compWins = 0;
    int tieWins = 0;

    String lastPlay = "";
    String lastComp = "";
    String lastResult = "";
    String stratUsed = "";

    CheatStrategy cheatStrat = new CheatStrategy();
    RandomStrategy randomStrat = new RandomStrategy();

    class LeastUsedStrategy implements Strategy
    {
        @Override
        public String getMove(String playerMove)
        {
            String compMove = "";
            if (playRock <= playPaper && playRock <= playScissor)
            {
                compMove = "P";
            }
            else if (playPaper <= playRock && playPaper <= playScissor)
            {
                compMove = "S";
            }
            else
            {
                compMove = "R";
            }
            return compMove;
        }
    }
    LeastUsedStrategy leastUsed = new LeastUsedStrategy();

    class MostUsedStrategy implements Strategy
    {
        @Override
        public String getMove(String playerMove)
        {
            String compMove = "";
            if (playRock >= playPaper && playRock >= playScissor)
            {
                compMove = "P";
            }
            else if (playPaper >= playRock && playPaper >= playScissor)
            {
                compMove = "S";
            }
            else
            {
                compMove = "R";
            }
            return compMove;
        }
    }
    MostUsedStrategy mostUsed = new MostUsedStrategy();

    class lastUsedStrategy implements Strategy
    {
        @Override
        public String getMove(String playerMove)
        {
            String compMove = "";
            switch (lastPlay)
            {
                case "R":
                    compMove = "P";
                    break;
                case "P":
                    compMove = "S";
                    break;
                case "S":
                    compMove = "R";
                    break;
                default:
                    compMove = "X";
                    break;
            }
            return compMove;
        }
    }
    lastUsedStrategy lastUsed = new lastUsedStrategy();



    public RockPaperScissorsFrame() {
        setTitle("Rock Paper Scissors");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        setLayout(new BorderLayout());

        createTitlePanel();
        add(titlePanel, BorderLayout.NORTH);

        createButtonsPanel();
        add(buttonPanel, BorderLayout.CENTER);

        createStatPanel();
        createResultsPanel();

        JPanel bottom = new JPanel();
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));
        bottom.add(statPanel);
        bottom.add(resultsPanel);

        add(bottom, BorderLayout.SOUTH);
        setVisible(true);
    }

    private void createTitlePanel()
    {
        titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("!!!!Rock Paper Scissors!!!!");
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 24));
        titlePanel.add(titleLabel);
    }

    private void  createButtonsPanel()
    {
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 4));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        rockButton = new JButton("Rock");
        paperButton = new JButton("Paper");
        scissorsButton = new JButton("Scissors");
        quitButton = new JButton("Quit");
        rockButton.setIcon(rock);
        paperButton.setIcon(paper);
        scissorsButton.setIcon(scissors);
        quitButton.setIcon(exit);
        rock.setImage(rock.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
        paper.setImage(paper.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
        scissors.setImage(scissors.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
        exit.setImage(exit.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
        buttonPanel.add(rockButton);
        buttonPanel.add(paperButton);
        buttonPanel.add(scissorsButton);
        buttonPanel.add(quitButton);

        rockButton.addActionListener((ActionEvent ae) -> {
            playRock++;
            lastPlay = "R";
            resolveMove("R");
        });
        paperButton.addActionListener((ActionEvent ae) -> {
            playPaper++;
            lastPlay = "P";
            resolveMove("P");
        });
        scissorsButton.addActionListener((ActionEvent ae) -> {
            playScissor++;
            lastPlay = "S";
            resolveMove("S");
        });

        quitButton.addActionListener((ActionEvent ae) -> {
            int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
            if (response == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });


    }

    private void  createStatPanel()
    {
        statPanel = new JPanel();
        JLabel playWinLabel = new JLabel("Player Wins: ");
        JLabel compWinLabel = new JLabel("Computer Wins: ");
        JLabel tieWinLabel = new JLabel("Ties: ");
        playWinTF = new JTextField(5);
        playWinTF.setText(0 + "");
        compWinTF = new JTextField(5);
        compWinTF.setText(0 + "");
        tieWinTF = new JTextField(5);
        tieWinTF.setText(0 + "");
        playWinTF.setEditable(false);
        compWinTF.setEditable(false);
        tieWinTF.setEditable(false);
        statPanel.add(playWinLabel);
        statPanel.add(playWinTF);
        statPanel.add(compWinLabel);
        statPanel.add(compWinTF);
        statPanel.add(tieWinLabel);
        statPanel.add(tieWinTF);
    }

    private void createResultsPanel()
    {
        resultsPanel = new JPanel();
        resultsTA = new JTextArea(10, 50);
        resultsTA.setEditable(false);
        resultsScroll = new JScrollPane(resultsTA);
        resultsScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        resultsScroll.setPreferredSize(new Dimension(600, 200));
        resultsPanel.add(resultsScroll);
    }

    public void resolveMove(String playerMove)
    {
        String compMove = getCompMove(playerMove);
        lastComp = compMove;
        if(playerMove.equals(compMove))
        {
            tieWins++;
            lastResult = "Tie";
        }
        else if((playerMove.equals("R") && compMove.equals("S")) || (playerMove.equals("P") && compMove.equals("R")) || (playerMove.equals("S") && compMove.equals("P")))
        {
            playWins++;
            lastResult = "Player Win";
        }
        else
        {
            compWins++;
            lastResult = "Computer Win";
        }
        playWinTF.setText(playWins + "");
        compWinTF.setText(compWins + "");
        tieWinTF.setText(tieWins + "");

        if(playerMove.equals("R") && compMove.equals("S"))
        {
            resultsTA.append("Rock crushes Scissors. Player wins! Computer's Strategy was: \n" + stratUsed + "\n\n");
        }
        else if(playerMove.equals("P") && compMove.equals("R"))
        {
            resultsTA.append("Paper covers Rock. Player wins! Computer's Strategy was: \n" + stratUsed + "\n\n");
        }
        else if(playerMove.equals("S") && compMove.equals("P"))
        {
            resultsTA.append("Scissors cuts Paper. Player wins! Computer's Strategy was: \n" + stratUsed + "\n\n");
        }
        else if(playerMove.equals(compMove))
        {
            resultsTA.append("It's a tie! Computer's Strategy was: \n" + stratUsed + "\n\n");
        }
        else if(compMove.equals("R") && playerMove.equals("S"))
        {
            resultsTA.append("Rock crushes Scissors. Computer wins! Computer's Strategy was: \n" + stratUsed + "\n\n");
        }
        else if(compMove.equals("P") && playerMove.equals("R"))
        {
            resultsTA.append("Paper covers Rock. Computer wins! Computer's Strategy was: \n" + stratUsed + "\n\n");
        }
        else if(compMove.equals("S") && playerMove.equals("P"))
        {
            resultsTA.append("Scissors cuts Paper. Computer wins! Computer's Strategy was: \n" + stratUsed + "\n\n");
        }
    }

    public String getCompMove(String playerMove)
    {
        java.util.Random rand = new Random();
        int prob = rand.nextInt(100) + 1;
        String compMove = "";
        if (lastPlay.equals(""))
        {
            if (prob <= 10) //cheater
            {
                stratUsed = "Cheat Strategy";
                compMove = cheatStrat.new Cheat().getMove(playerMove);
            } else if (prob <= 35) // least used
            {
                stratUsed = "Least Used Strategy";
                compMove = leastUsed.getMove(playerMove);
            } else if (prob <= 60) //most used
            {
                stratUsed = "Most Used Strategy";
                compMove = mostUsed.getMove(playerMove);
            } else //random
            {
                stratUsed = "Random Strategy";
                compMove = randomStrat.new Random().getMove(playerMove);
            }
            return compMove;
        }
       else
        {
            if (prob <= 10) //cheater
            {
                stratUsed = "Cheat Strategy";
                compMove = cheatStrat.new Cheat().getMove(playerMove);
            } else if (prob <= 30) // least used
            {
                stratUsed = "Least Used Strategy";
                compMove = leastUsed.getMove(playerMove);
            } else if (prob <= 50) //most used
            {
                stratUsed = "Most Used Strategy";
                compMove = mostUsed.getMove(playerMove);
            } else if (prob <= 70) // last used
            {
                stratUsed = "Last Used Strategy";
                compMove = lastUsed.getMove(playerMove);
            } else //random
            {
                stratUsed = "Random Strategy";
                compMove = randomStrat.new Random().getMove(playerMove);
            }
            return compMove;
        }
    }



    static void main (String[] args)
    {
        RockPaperScissorsFrame frame = new RockPaperScissorsFrame();
    }
}
