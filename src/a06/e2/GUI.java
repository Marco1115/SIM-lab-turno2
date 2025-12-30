package a06.e2;

import javax.swing.*;
import java.util.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GUI extends JFrame {
    
    private static final long serialVersionUID = -6218820567019985015L;
    private final Map<JButton, Position> cells = new HashMap<>();
    private final Logics logics;
    
    public GUI(final int size) {

        this.logics = new LogicsImpl(size);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(70*size, 70*size);
        
        JPanel panel = new JPanel(new GridLayout(size,size));
        this.getContentPane().add(panel);
        
        ActionListener al = e -> {
            var jb = (JButton)e.getSource();
            Position pos = cells.get(jb);
        	jb.setText(String.valueOf(logics.getValue(pos)));
            var selectedCells = logics.select(pos);
            if (selectedCells.isPresent()) {
                updateCells(selectedCells.get());
            }
        };
                
        for (int i=0; i<size; i++){
            for (int j=0; j<size; j++){
            	var pos = new Position(j,i);
                final JButton jb = new JButton("");
                this.cells.put(jb, pos);
                jb.addActionListener(al);
                panel.add(jb);
            }
        }
        this.setVisible(true);
    }
    
    private void updateCells(Pair<Position, Position> pair) {
        JButton b1 = getButtonFromPos(pair.getX());
        JButton b2 = getButtonFromPos(pair.getY());
        if (logics.areMatching(pair.getX(), pair.getY())) {
            b1.setEnabled(false);
            b2.setEnabled(false);
            if (logics.isFinished()) {
                for (var entry:cells.entrySet()) {
                    entry.getKey().setEnabled(false);
                }
            }
        } else {
            b1.setText("");
            b2.setText("");
        }
    }

    private JButton getButtonFromPos(Position Pos) {
        for (var entry: cells.entrySet()) {
            if (entry.getValue().equals(Pos)) {
                return entry.getKey();
            }
        }
        throw new IllegalArgumentException("Invalid position");
    }
}
