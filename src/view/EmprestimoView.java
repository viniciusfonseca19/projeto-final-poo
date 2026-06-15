package view;

import javax.swing.*;

public class EmprestimoView extends JFrame {

    public EmprestimoView() {

        setTitle("Empréstimos");

        add(new JLabel("Tela de Empréstimos",
                SwingConstants.CENTER));

        setSize(500,300);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}