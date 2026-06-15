package view;

// Importa tudo do plugin Swing
import javax.swing.*;
// Importa tudo do plugin AWT -> fornece cores, fontes, layouts e etc
import java.awt.*;

// Herda tudo de JFrame (ou seja cria uma janela)
public class MenuView extends JFrame {

    // Construtor
    public MenuView() {

        setTitle("Sistema de Biblioteca");// DEFINE O TÍTULO DA JANELA
        setSize(800, 500);// DEFINE O TAMANHO DA JANELA
        setLocationRelativeTo(null);// CENTRALIZA A JANELA NA TELA
        setDefaultCloseOperation(EXIT_ON_CLOSE);// FECHA O PROGRAMA AO FECHAR A JANELA

        // Cria uma barra de menus
        JMenuBar menuBar = new JMenuBar();

        // Cria o menu Arquivo
        JMenu menuArquivo = new JMenu("Arquivo");

        // Cria os itens do menu Arquivo
        JMenuItem logout = new JMenuItem("Logout");
        JMenuItem sair = new JMenuItem("Sair");

        // Adiciona os itens ao menu
        menuArquivo.add(logout);
        menuArquivo.addSeparator();// ADICIONA UMA LINHA SEPARADORA
        menuArquivo.add(sair);

        // Cria o menu Cadastros
        JMenu menuCadastros = new JMenu("Cadastros");

        // Cria os itens do menu Cadastros
        JMenuItem livros = new JMenuItem("Livros");
        JMenuItem alunos = new JMenuItem("Alunos");

        // Adiciona os itens ao menu
        menuCadastros.add(livros);
        menuCadastros.add(alunos);

        // Cria o menu Movimentações
        JMenu menuMov = new JMenu("Movimentações");

        // Cria os itens do menu Movimentações
        JMenuItem emprestimos = new JMenuItem("Empréstimos");
        JMenuItem devolucoes = new JMenuItem("Devoluções");

        // Adiciona os itens ao menu
        menuMov.add(emprestimos);
        menuMov.add(devolucoes);
        menuBar.add(menuArquivo);// ADICIONA O MENU ARQUIVO
        menuBar.add(menuCadastros);// ADICIONA O MENU CADASTROS
        menuBar.add(menuMov);// ADICIONA O MENU MOVIMENTAÇÕES

        // Define a barra de menus da janela
        setJMenuBar(menuBar);

        // Cria o título principal
        JLabel titulo = new JLabel("Sistema de Biblioteca");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));// DEFINE FONTE E TAMANHO
        titulo.setHorizontalAlignment(SwingConstants.CENTER);// CENTRALIZA O TEXTO

        // Cria o subtítulo
        JLabel subtitulo = new JLabel("Bem-vindo ao sistema");
        subtitulo.setHorizontalAlignment(SwingConstants.CENTER);// CENTRALIZA O TEXTO

        // Define que o layout da janela será BorderLayout
        setLayout(new BorderLayout());

        // Cria um painel com 2 linhas e 1 coluna
        JPanel painel = new JPanel(new GridLayout(2,1));

        // Adiciona os componentes ao painel
        painel.add(titulo);
        painel.add(subtitulo);

        // Adiciona o painel ao centro da janela
        add(painel, BorderLayout.CENTER);

        // Ao clicar em Sair fecha o programa
        sair.addActionListener(e -> System.exit(0));

        // Ao clicar em Logout volta para a tela de login
        logout.addActionListener(e -> {
            new LoginView();// ABRE A TELA DE LOGIN
            dispose();// FECHA O MENU
        });

        // Ao clicar em Livros abre a tela de livros
        livros.addActionListener(e -> new LivroView());

        // Ao clicar em Alunos abre a tela de alunos
        alunos.addActionListener(e -> new AlunoView());

        // Ao clicar em Empréstimos abre a tela de empréstimos
        emprestimos.addActionListener(event -> new EmprestimoView());

        // Ao clicar em Devoluções abre a tela de devoluções
        devolucoes.addActionListener(event -> new DevolucaoView());

        // Torna a janela visível
        setVisible(true);
    }
}