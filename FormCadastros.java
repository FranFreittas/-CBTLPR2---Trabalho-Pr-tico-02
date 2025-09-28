//ALUNOS: LARYSSA BARBOSA SOARES E MELISSA ESCARMELOTO GUEDES

import java.util.UUID; // gera id unico
import java.awt.*;  // biblioteca para interface/componentes
import java.awt.event.*; // eventos (cliques, janelas)
import java.util.ArrayList; // listas
import java.util.List;
import javax.swing.JOptionPane; // para mostrar mensagem

// ATIVIDADE A
class Aluno {
    private UUID uuid; // private protege os dados
    private String nome;
    private int idade;
    private String endereco;

    public Aluno(String nome, int idade, String endereco) { // inicia atributos
        this.uuid = UUID.randomUUID();
        this.nome = nome;
        this.idade = idade;
        this.endereco = endereco;
    }

    public String getNome() { return nome; }
    public UUID getUuid() { return uuid; }

    @Override
    public String toString() {
        return "ID: " + uuid + "\nNome: " + nome + "\nIdade: " + idade + "\nEndereco: " + endereco;
    }
}

// ATIVIDADE B
public class FormCadastros extends Frame implements ActionListener { // para fazer eventos
    private Label lblNome = new Label("Nome:");
    private Label lblIdade = new Label("Idade:");
    private Label lblEndereco = new Label("Endereco:");

    private TextField txtNome = new TextField(20);
    private TextField txtIdade = new TextField(20);
    private TextField txtEndereco = new TextField(20);

    private Button btnOK = new Button("OK");
    private Button btnLimpar = new Button("Limpar");
    private Button btnMostrar = new Button("Mostrar");
    private Button btnSair = new Button("Sair");

    private List<Aluno> listaAlunos = new ArrayList<>();

    public FormCadastros() {
        setTitle("TP02-LP471");
        setSize(400, 250);
        setLayout(new GridLayout(4, 2, 10, 10)); // 4 linhas x 2 colunas

        // adiciona labels e campos
        add(lblNome); add(txtNome);
        add(lblIdade); add(txtIdade);
        add(lblEndereco); add(txtEndereco);

        // painel de botoes
        Panel painelBotoes = new Panel(new FlowLayout());
        painelBotoes.add(btnOK);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnMostrar);
        painelBotoes.add(btnSair);
        add(painelBotoes);

        // adiciona eventos aos botoes
        btnOK.addActionListener(this);
        btnLimpar.addActionListener(this);
        btnMostrar.addActionListener(this);
        btnSair.addActionListener(this);

        // eventos da janela: só fecha a janela
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0); // fecha a janela
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        // i - OK: cadastra aluno
        if (src == btnOK) {
            String nome = txtNome.getText();
            String endereco = txtEndereco.getText();
            int idade = Integer.parseInt(txtIdade.getText());
            listaAlunos.add(new Aluno(nome, idade, endereco));
            limparCampos();

        // ii - Limpar: limpa campos
        } else if (src == btnLimpar) {
            limparCampos();

        // iii - Mostrar: mostra nomes e ids de todos os alunos cadastrados
        } else if (src == btnMostrar) {
            if (listaAlunos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhum aluno cadastrado!");
            } else {
                StringBuilder sb = new StringBuilder();
                for (Aluno a : listaAlunos) {
                    sb.append("ID: ").append(a.getUuid()).append(" - Nome: ").append(a.getNome()).append("\n");
                }
                JOptionPane.showMessageDialog(this, sb.toString());
            }

        // iv - Sair: fecha app
        } else if (src == btnSair) {
            System.exit(0);
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtIdade.setText("");
        txtEndereco.setText("");
    }

    public static void main(String[] args) {
        new FormCadastros();
    }

    //ATIVIDADE C
}
