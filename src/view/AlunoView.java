package view;

//Importa o plugin swing
import javax.swing.*;

//Herda tudo de JFrame (ou seja cria um janela)
public class AlunoView extends JFrame {

    public AlunoView() {

        //DEFINE UM TÍTULO PARA O MENU
        setTitle("Cadastro de Alunos");

        //ADICIONA UM NOVO COMPONENTE DE TEXTO
        add(new JLabel("Tela de Cadastro de Alunos",
                SwingConstants.CENTER));//DEFINE O ALINHAMENTO DO TEXTO

        setSize(500,300);//TAMANHO DA JANELA 500 LARGURA E 300 ALTURA (SCREEN PIXELS)
        setLocationRelativeTo(null);//CENTRALIZA O TEXTO NA TELA
        setVisible(true);//DEIXA A JANELA VISÍVEL
    }
}