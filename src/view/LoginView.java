package view;

//Importa o LoginController
import controller.LoginController;

//Importa tudo do plugin swing
import javax.swing.*;
//Importa tudo do plugin AWT -> fornece cores, fontes, layouts e etc
import java.awt.*;

//Herda tudo de JFrame (ou seja cria uma janela)
public class LoginView extends JFrame {

    //Liga o view com o controller
    private LoginController controller;

    //Cria um objeto para definir um título
    JLabel titulo = new JLabel("Sistema de Biblioteca");
    //Cria um objeto para definir um subtitulo
    JLabel subtitulo = new JLabel("Faça login para continuar");

    //Cria um objeto para definir uma label para cada campo
    JLabel nomeLabel = new JLabel("Usuário");
    JLabel senhaLabel = new JLabel("Senha");

    //Cria um objeto para a parte de entrada do usuário ou seja a parte em que o usuario digita
    JTextField usuario = new JTextField();
    JPasswordField senha = new JPasswordField();

    //Cria dois objetos para criar botões, um de emtrar e um de limpar os dados digitados
    JButton entrar = new JButton("ENTRAR");
    JButton limpar = new JButton("LIMPAR");

    //Construtor
    public LoginView() {

        //Cria o objeto do controller
        controller = new LoginController();

        setTitle("Login");//TITULO
        setSize(550, 420);//DEFINI TAMANHO EM ALTURA E LARGURA
        setLayout(null);//Defini que o layout será manual (ou seja definido por mim mesmo)
        setDefaultCloseOperation(EXIT_ON_CLOSE);//Fecha o programa ao fechar a janela
        setLocationRelativeTo(null);//Centralize a janela na tela ao r0odar o projeto

        //Pega um atributo do AWT plugin -> defini as configurações para cor preta
        getContentPane().setBackground(new Color(18,18,18));

        //Defini localização do título | X -> Distância da esqueda | Y -> Distância da direita | width -> Largura | height -> Altura
        titulo.setBounds(120, 30, 350, 40);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 30));//DEFINI O TAMANHO E O TIPO DE FONTE
        titulo.setForeground(new Color(240,240,240));//DEFINI AS CONFIGURAQÇÕES  RGB DO TITULO


        // SUBTÍTULO
        subtitulo.setBounds(0, 70, 550, 20);
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(170,170,170));
        subtitulo.setHorizontalAlignment(SwingConstants.CENTER);//DEFINI O ALINHAMENTO HORIZONTAL DO TEXTO

        // LABEL USUÁRIO
        nomeLabel.setBounds(90, 130, 100, 20);
        nomeLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        nomeLabel.setForeground(Color.WHITE);//DEFINI A COR DO TEXTO DO LABEL

        // CAMPO USUÁRIO
        usuario.setBounds(90, 155, 350, 40);
        usuario.setFont(new Font("SansSerif", Font.PLAIN, 16));
        usuario.setBackground(new Color(35,35,35));
        usuario.setForeground(Color.WHITE);//DEFINI A COR DO TEXTO DIGITADO
        usuario.setCaretColor(Color.WHITE);
        usuario.setBorder(
                BorderFactory.createLineBorder(
                        new Color(70,70,70), 2));

        // LABEL SENHA
        senhaLabel.setBounds(90, 220, 100, 20);
        senhaLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        senhaLabel.setForeground(Color.WHITE);

        // CAMPO SENHA
        senha.setBounds(90, 245, 350, 40);
        senha.setFont(new Font("SansSerif", Font.PLAIN, 16));
        senha.setBackground(new Color(35,35,35));
        senha.setForeground(Color.WHITE);
        senha.setCaretColor(Color.WHITE);//Defini a cor do cursor ao cliar para digitar
        //DEFINI  COR DAS BORDAS
        senha.setBorder(
                BorderFactory.createLineBorder(
                        new Color(70,70,70), 2));


        // BOTÃO ENTRAR
        entrar.setBounds(90, 320, 170, 45);//DEFINI POSIÇÃO E TAMANHO DO BOTÃO
        entrar.setFont(new Font("SansSerif", Font.BOLD, 14));//DEFINI FONTE DO TEXTO DO BOTÃO (negrito e tamanho 14)
        entrar.setBackground(new Color(0,120,215));//DEFINI A COR DE FUNDO -> AZUL
        entrar.setForeground(Color.WHITE);//DEFINI A COR DO TEXTO -> BRANCO
        entrar.setFocusPainted(false);//REMOVE O EFEITO DE BORDA AO CLICAR NO BOTÃO
        entrar.setBorderPainted(false);//REMOVE BORDA PADRÃO DO BOTÃO

        // BOTÃO LIMPAR
        limpar.setBounds(270, 320, 170, 45);//DEFINI POSIÇÃO E TAMANHO DO BOTÃO
        limpar.setFont(new Font("SansSerif", Font.BOLD, 14));//DEFINI FONTE DO TEXTO DO BOTÃO (negrito e tamanho 14)
        limpar.setBackground(new Color(45,45,45));//DEFINI A COR DE FUNDO -> PRETO
        limpar.setForeground(Color.WHITE);//DEFINI A COR DO TEXTO -> BRANCO
        limpar.setFocusPainted(false);//REMOVE O EFEITO DE BORDA AO CLICAR NO BOTÃO
        limpar.setBorderPainted(false);//REMOVE BORDA PADRÃO DO BOTÃO

        // ADICIONA COMPONENTES
        add(titulo);//adiciona titulo na tela
        add(subtitulo);//adiciona subtitulo na tela
        add(nomeLabel);//adiciona label de usuario na tela
        add(usuario);//adiciona o campo de entrada do usuario na tela
        add(senhaLabel);//adiciona label de senha na tela
        add(senha);//adiciona o campo de entrada da senha na tela
        add(entrar);//adiciona o botão entrar na tela
        add(limpar);//adiciona o botão limpar na tela

        // EVENTO LOGIN
        entrar.addActionListener(e -> fazerLogin());//AO CLICAR NO BOTÃO EXECUTA O METODO fazerLogin

        // EVENTO LIMPAR
        limpar.addActionListener(e -> {
            usuario.setText("");
            senha.setText("");
        });//AO CLICAR NO BOTÃO LIMPAR APAGA O QUE ESTÁ NO USUÁRIO E NA SENHA

        setVisible(true);//FAZ A JANELA PARECER NA TELA
    }

    //METODO fazerLogin
    private void fazerLogin() {

        //PEGA O USUARIO QUE FOI DIGITADO NO CAMPO USUARIO
        String user = usuario.getText();
        //CRIA UM OBJETO PARA TRANSFORMAR O QUE FOI DIGITADO EM TEXTO NORMAL E PEGA ELE
        String pass = new String(senha.getPassword());

        //Verifica se os usuarios e senha estão corretos
        if(controller.autenticar(user, pass)) {

            //SE ESTIVER CORRETO ABRE O MENU
            new MenuView();
            dispose();//FECHA A TELA DE LOGIN

        } else {

            //SE NÃO ABRE UMA CAIXA DE MENSAGEM
            JOptionPane.showMessageDialog(
                    this,//ABRE O ALERTA
                    "Usuário ou senha inválidos"//aparece essa mensagem
            );
        }
    }
}