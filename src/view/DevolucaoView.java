package view;

//Importa no plugin swing
import javax.swing.*;

//Herda tudo de JFrame (ou seja cria uma janela
public class DevolucaoView extends JFrame {

    public DevolucaoView() {

        //DEFINE UM TÍTULO PARA O MENU
        setTitle("Devouluções");

        //ADICIONA UM NOVO COMPONENTE DE TEXTO
        add(new JLabel("Tela de Devoluções",
                SwingConstants.CENTER));//DEFINE UM ALINHAMENTO DE TEXTO

        setSize(500,300);//TAMANHO DA JANELA 500 LARGURA E 300 ALTURA (SCREEN PIXELS)
        setLocationRelativeTo(null);//CENTRALIZA O TEXTO NA TELA
        setVisible(true);;//DEIXA A JANELA VISÍVEL
    }
}