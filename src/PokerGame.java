import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PokerGame {
    private final Color table = new Color(20, 92, 67);
    private final JFrame frame = new JFrame("扑克牌比大小");
    private final JLabel playerCard = new JLabel("?", SwingConstants.CENTER);
    private final JLabel computerCard = new JLabel("?", SwingConstants.CENTER);
    private final JLabel message = new JLabel("", SwingConstants.CENTER);
    private final JLabel score = new JLabel("", SwingConstants.CENTER);
    private final JButton drawButton = new JButton("发牌");
    private final List<Integer> deck = new ArrayList<>();
    private final String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
    private final String[] suits = {"♠", "♥", "♣", "♦"};
    private int round, wins, losses, ties;

    private void show() {
        JPanel root = new JPanel(new BorderLayout(0, 14));
        root.setBackground(table);
        root.setBorder(new EmptyBorder(20, 24, 20, 24));
        JPanel top = new JPanel(new GridLayout(2, 1));
        top.setOpaque(false);
        JLabel title = new JLabel("扑克牌 · 比大小", SwingConstants.CENTER);
        title.setFont(new Font("Microsoft YaHei", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        JLabel rules = new JLabel("每回合各抽一张，2 最小、A 最大；花色不分大小。共 10 回合。", SwingConstants.CENTER);
        rules.setForeground(new Color(218, 232, 219));
        rules.setFont(new Font("Microsoft YaHei", Font.PLAIN, 14));
        top.add(title);
        top.add(rules);
        JPanel cards = new JPanel(new GridLayout(1, 2, 24, 0));
        cards.setOpaque(false);
        cards.add(makeCard("你", playerCard));
        cards.add(makeCard("电脑", computerCard));
        JPanel bottom = new JPanel(new GridLayout(3, 1, 0, 8));
        bottom.setOpaque(false);
        message.setForeground(Color.WHITE);
        message.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        score.setForeground(new Color(218, 232, 219));
        score.setFont(new Font("Microsoft YaHei", Font.PLAIN, 15));
        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        JButton reset = new JButton("重新开始");
        drawButton.addActionListener(e -> playRound());
        reset.addActionListener(e -> newGame());
        buttons.add(drawButton);
        buttons.add(reset);
        bottom.add(message);
        bottom.add(score);
        bottom.add(buttons);
        root.add(top, BorderLayout.NORTH);
        root.add(cards, BorderLayout.CENTER);
        root.add(bottom, BorderLayout.SOUTH);
        frame.setContentPane(root);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(720, 520);
        frame.setLocationRelativeTo(null);
        newGame();
        frame.setVisible(true);

    }

    private JPanel makeCard(String name, JLabel card) {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setOpaque(false);
        JLabel caption = new JLabel(name, SwingConstants.CENTER);
        caption.setFont(new Font("Microsoft YaHei", Font.BOLD, 17));
        caption.setForeground(Color.WHITE);
        card.setOpaque(true);
        card.setBackground(new Color(250, 249, 242));
        card.setForeground(new Color(30, 35, 34));
        card.setFont(new Font("Segoe UI Symbol", Font.BOLD, 48));
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 210), 2));
        panel.add(caption, BorderLayout.NORTH);
        panel.add(card, BorderLayout.CENTER);
        return panel;

    }

    private void newGame() {
        deck.clear();
        for (int i = 0; i < 52; i++) deck.add(i);
        Collections.shuffle(deck);
        round = wins = losses = ties = 0;
        playerCard.setText("?");
        computerCard.setText("?");
        playerCard.setForeground(new Color(30, 35, 34));
        computerCard.setForeground(new Color(30, 35, 34));
        message.setText("点击发牌，开始比大小！");
        drawButton.setEnabled(true);
        updateScore();

    }

    private void playRound() {
        if (round >= 10) return;
        int a = deck.get(round * 2);
        int b = deck.get(round * 2 + 1);
        round++;
        showCard(playerCard, a);
        showCard(computerCard, b);
        int result = Integer.compare(a % 13, b % 13);
        if (result > 0) wins++;
        else if (result < 0) losses++;
        else ties++;
        message.setText(result > 0 ? "本回合你赢了！" : result < 0 ? "本回合电脑赢了！" : "本回合平局！");
        if (round == 10) {
            drawButton.setEnabled(false);
            message.setText(wins > losses ? "游戏结束：你赢了！" : wins < losses ? "游戏结束：电脑赢了！" : "游戏结束：平局！");
        }
        updateScore();
    }

    private void showCard(JLabel label, int card) {
        String suit = suits[card / 13];
        label.setText(suit + " " + ranks[card % 13]);
        label.setForeground(suit.equals("♥") || suit.equals("♦") ? new Color(190, 45, 45) : new Color(30, 35, 34));
    }

    private void updateScore() {
        score.setText("回合 " + round + " / 10    胜 " + wins + "    负 " + losses + "    平 " + ties);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PokerGame().show());
    }

}