
package game_app;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TicTacToe {
    int boardwidth = 600;
    int boardheight = 700;
    
    JFrame frame = new JFrame("Tic-Tac-Toe");
    JLabel textlabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();
    JLabel scoreLabel = new JLabel();
    JPanel bottomPanel = new JPanel();
    JButton[][] board = new JButton[3][3];
    String playerx = "x";
    String playero = "o";
    String currentPlayer = playerx;
    boolean gameOver = false;
    int turns = 0;

    int scoreX = 0;
    int scoreO = 0;
    
    TicTacToe(){
        frame.setVisible(true);
        frame.setSize(boardwidth, boardheight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        
        textlabel.setBackground(Color.darkGray);
        textlabel.setForeground(Color.white);
        textlabel.setFont(new Font("Arial", Font.BOLD, 50));
        textlabel.setHorizontalAlignment(JLabel.CENTER);
        textlabel.setText("Tic-Tac-Toe");
        textlabel.setOpaque(true);
        
        textPanel.setLayout(new BorderLayout());
        textPanel.add(textlabel);
        frame.add(textPanel, BorderLayout.NORTH);

        scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        scoreLabel.setHorizontalAlignment(JLabel.CENTER);
        updateScore();
        textPanel.add(scoreLabel, BorderLayout.SOUTH);
        
        boardPanel.setLayout(new GridLayout(3, 3));
        boardPanel.setBackground(Color.darkGray);
        frame.add(boardPanel);
        
        for(int r = 0; r < 3; r++){
            for(int c = 0; c< 3; c++){
                JButton tile = new JButton();
                board[r][c] = tile;
                boardPanel.add(tile);
                
                tile.setBackground(Color.darkGray);
                tile.setForeground(Color.white);
                tile.setFont(new Font("Arial", Font.BOLD, 120));
                tile.setFocusable(false);
                //tile.setText(currentPlayer);
                
                tile.addActionListener(new ActionListener(){
                    @Override
                    public void actionPerformed(ActionEvent e){
                        if(gameOver) return;
                        JButton tile = (JButton) e.getSource();
                        if(tile.getText().equals("")){
                            tile.setText(currentPlayer);
                            turns++;
                            checkwinner();
                            if(!gameOver){
                                currentPlayer =  currentPlayer.equals(playerx) ? playero : playerx;  
                                textlabel.setText(currentPlayer + "'s turn.");
                            }
                            
                        }
                        
                     
                     
                     
                    }
                    
                });
            }
            
        }
       bottomPanel.setLayout(new FlowLayout());
        JButton restartButton = new JButton("Restart");
        restartButton.setFont(new Font("Arial", Font.BOLD, 20));
        restartButton.addActionListener(e -> resetBoard());
        bottomPanel.add(restartButton);
        frame.add(bottomPanel, BorderLayout.SOUTH);    
    }
    void checkwinner(){
        //horizontal
        for(int r = 0; r < 3; r++ ){
            if(board[r][0].getText().equals("")) continue;
            if(board[r][0].getText() == board[r][1].getText() &&
               board[r][1].getText() == board[r][2].getText()){
                for(int i = 0; i < 3; i++){
                    setwinner(board[r][i]);
                }
                updateScores();
                gameOver = true;
                return;
            }
            
        }
        //vertical
        for(int c = 0; c < 3; c++){
            if(board[0][c].getText().equals("")) continue;
            if(board[0][c].getText() == board[1][c].getText() &&
               board[1][c].getText() == board[2][c].getText()){
                for(int i = 0; i < 3; i++){
                    setwinner(board[i][c]);
                }
                updateScores();
                gameOver = true;
                return;
            }
        
        }
        
        //diagonal
        if(board[0][0].getText() == board[1][1].getText() &&
               board[1][1].getText() == board[2][2].getText() &&
                board[0][0].getText() != ""){
                for(int i = 0; i < 3; i++){
                    setwinner(board[i][i]);
                }
                updateScores();
                gameOver = true;
                return;
        }
        // anti-daigonal
        if(board[0][2].getText() == board[1][1].getText() &&
               board[1][1].getText() == board[2][0].getText() &&
                board[0][2].getText() != ""){
                for(int i = 0; i < 3; i++){
                    setwinner(board[0][2]);
                    setwinner(board[2][0]);
                    setwinner(board[1][1]);
                    
                }
                updateScores();
                gameOver = true;
                return;
        }
        
        if(turns == 9){
            for(int r = 0; r < 3; r++){
                for(int c = 0; c < 3; c++){
                    setTie(board[r][c]);
                
                }
            }
            gameOver = true;
        }
        
    }
    
    void setwinner(JButton tile){
        tile.setForeground(Color.green);
        tile.setBackground(Color.gray);
        textlabel.setText(currentPlayer + " is the winner");
        
    }
    void setTie(JButton tile){
        tile.setForeground(Color.orange);
        tile.setBackground(Color.gray);
        textlabel.setText("Tie!");
    }

    void resetBoard(){
        for(int r = 0; r < 3; r++){
            for(int c = 0; c < 3; c++){
                board[r][c].setText("");
                board[r][c].setForeground(Color.white);
                board[r][c].setBackground(Color.darkGray);
            }
        }
        turns = 0;
        gameOver = false;
        currentPlayer = playerx;
        textlabel.setText("Tic-Tac-Toe");
    }

    void updateScores(){
        if(currentPlayer.equals(playerx)) scoreX++;
        else scoreO++;
        updateScore();
    }

    void updateScore(){
        scoreLabel.setText("Score - X: " + scoreX + " | O: " + scoreO);
    }
}
