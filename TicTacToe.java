import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToe extends JFrame implements ActionListener {
    private int n;
    private JButton[][] buttons;
    private boolean xTurn = true;

    public TicTacToe(int n) {
        this.n = n;
        buttons = new JButton[n][n];

        setTitle("Tic Tac Toe " + n + "x" + n);
        setLayout(new GridLayout(n, n));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // create grid of buttons
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(new Font("Arial", Font.BOLD, 40));
                buttons[i][j].setFocusPainted(false);
                buttons[i][j].addActionListener(this);
                add(buttons[i][j]);
            }
        }

        setSize(n * 100, n * 100);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton btn = (JButton) e.getSource();
        if (!btn.getText().equals("")) return; // ignore if already clicked

        btn.setText(xTurn ? "X" : "O");
        if (checkWin()) {
            JOptionPane.showMessageDialog(this, (xTurn ? "X" : "O") + " wins!");
            resetGame();
            return;
        } else if (isDraw()) {
            JOptionPane.showMessageDialog(this, "It's a draw!");
            resetGame();
            return;
        }

        xTurn = !xTurn;
    }

    private boolean checkWin() {
        String symbol = xTurn ? "X" : "O";

        // check rows
        for (int i = 0; i < n; i++) {
            boolean win = true;
            for (int j = 0; j < n; j++) {
                if (!buttons[i][j].getText().equals(symbol)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // check columns
        for (int j = 0; j < n; j++) {
            boolean win = true;
            for (int i = 0; i < n; i++) {
                if (!buttons[i][j].getText().equals(symbol)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // check main diagonal
        boolean win = true;
        for (int i = 0; i < n; i++) {
            if (!buttons[i][i].getText().equals(symbol)) {
                win = false;
                break;
            }
        }
        if (win) return true;

        // check anti-diagonal
        win = true;
        for (int i = 0; i < n; i++) {
            if (!buttons[i][n - 1 - i].getText().equals(symbol)) {
                win = false;
                break;
            }
        }
        if (win) return true;

        return false;
    }

    private boolean isDraw() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (buttons[i][j].getText().equals("")) return false;
            }
        }
        return true;
    }

    private void resetGame() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                buttons[i][j].setText("");
            }
        }
        xTurn = true;
    }

    public static void main(String[] args) {
        String input = JOptionPane.showInputDialog("Enter grid size (n):");
        int n;
        try {
            n = Integer.parseInt(input);
            if (n < 3) {
                JOptionPane.showMessageDialog(null, "Grid size must be >= 3");
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid input");
            return;
        }

        new TicTacToe(n);
    }
}
