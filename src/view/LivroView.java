package view;

import javax.swing.*;

public class LivroView extends JFrame {

    public LivroView() {

        setTitle("Cadastro de Livros");

        add(new JLabel("Tela de Cadastro de Livros",
                SwingConstants.CENTER));

        setSize(500,300);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}