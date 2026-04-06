import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class SwingFirst {
    public static void main(String[] args) throws Exception {
        //fazendo com que surja uma janela
        JFrame janela = new JFrame(); 

        //adicionando um botao
        JButton botaoLogar = new JButton("Logar");
        botaoLogar.setBounds(50, 230, 100, 30); //definindo onde o botao ira ser posicionado

        //adicionando um texto estatico na janela
        JLabel labelUsuario = new JLabel("Usuario:");
        labelUsuario.setBounds(50, 50, 100, 30); //definindo o tamanho da label usuario
        
        //adicionando um campo para escrita do usuario
        JTextField campoUsuario = new JTextField();       
        campoUsuario.setBounds(50, 80, 100, 30); //definindo tamanho do campo para o usuario digitar
            
        //adicionando um campo para escrita da senha
        JPasswordField campoSenha = new JPasswordField();
        campoSenha.setBounds(50, 180, 100, 30); //definindo tamanho do campo para o usuario digitar a senha

        //adicionando um texto estatico na janela
        JLabel labelSenha = new JLabel("Senha:");
        labelSenha.setBounds(50, 150, 100, 30); //definindo o tamanho da label senha

        //caso o botao seja apertado
        botaoLogar.addActionListener(new ActionListener() {
            
            @Override
            public void actionPerformed(ActionEvent e) {

                String usuario = campoUsuario.getText(); //fazendo a leitura do que foi escrito no campoUsuario
                String senha = new String (campoSenha.getPassword()); //fazendo a leitura do que foi escrito no campoSenha junto com a conversao para char "new String ();"
                System.out.printf("Usuário: %s\nSenha: %s", usuario, senha); //mostrando qual foi o usuario escrito e qual foi a senha escrita
                campoUsuario.setText(""); //assim que o botao for clicado o campo usuario irá ficar vazio
                campoSenha.setText(""); //assim que o botao for clicado o campo usuario irá ficar vazio//assim que o botao for clicado o campo usuario irá ficar vazio
            }
        });

        //para o botao nunca ter um espaço definido  
        janela.setLayout(null);

        // add ---> adicionar na janela
        janela.add(botaoLogar); //adicionando um botao a janela
        janela.add(labelUsuario); //adicionando uma label "usuario"a janela 
        janela.add(campoUsuario); //adicionando o campo para escrita na janela
        janela.add(campoSenha); //adicionando o campo para escrita na janela
        janela.add(labelSenha); //adicionando uma label "senha"a janela

        //definir a janela em si
        janela.setBounds(0, 0, 400, 400); //definindo o tamanho dessa janela
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //definindo que ao clicar em fechar ele encerre o programa por completo
        janela.setVisible(true); //sempre que a janela for executada ela esteja visivel

    }
}
