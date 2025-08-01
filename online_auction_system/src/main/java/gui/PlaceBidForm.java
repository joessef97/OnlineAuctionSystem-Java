package gui;

import model.*;
import pattern.*;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class PlaceBidForm {
    private JTextArea bidDisplay;
    private AuctionSession session;
    private AuctionManager auctionManager;

    public PlaceBidForm() {
        // Set up auction session and pattern objects
        session = new AuctionSession("MacBook Pro");
        auctionManager = new StandardAuctionManager();

        // Add a sample observer (Bidder)
        Bidder observer = new Bidder("Sara", "observer");
        session.attach(observer);

        // GUI setup
        JFrame frame = new JFrame("Place Bid");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        frame.add(panel);

        placeComponents(panel);

        frame.setVisible(true);
    }

    private void placeComponents(JPanel panel) {
        JLabel bidLabel = new JLabel("Enter Bid:");
        bidLabel.setBounds(10, 10, 100, 25);
        panel.add(bidLabel);

        JTextField bidField = new JTextField();
        bidField.setBounds(100, 10, 100, 25);
        panel.add(bidField);

        JButton bidButton = new JButton("Submit Bid");
        bidButton.setBounds(210, 10, 120, 25);
        panel.add(bidButton);

        bidDisplay = new JTextArea();
        bidDisplay.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(bidDisplay);
        scrollPane.setBounds(10, 50, 360, 180);
        panel.add(scrollPane);

        bidButton.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(bidField.getText());

                // Bidder creating the bid
                Bidder bidder = new Bidder("Anonymous", "123");
                Bid bid = new Bid(bidder, amount);

                // Run auction using Template Method
                auctionManager.runAuction(session, bid);

                // Update bid display
                updateBidDisplay();

                bidField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Please enter a valid number.");
            }
        });
    }

    private void updateBidDisplay() {
        StringBuilder sb = new StringBuilder();
        for (Bid bid : session.getAllBids()) {
            sb.append(bid.getBidder().getUsername())
              .append(": $")
              .append(bid.getAmount())
              .append("\n");
        }
        bidDisplay.setText(sb.toString());
    }
}
