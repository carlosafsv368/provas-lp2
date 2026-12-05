package cliente;
import comum.Veiculo;
import comum.iServidor;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.Naming;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Janela extends JFrame {

    String campos[];// = {"id","nome","email","genero","turma"};
    JLabel lblId, lblModelo, lblAno, lblQuilometragem, lblCambio;
    JTextField txtId, txtModelo, txtAno, txtQuilometragem, txtCambio;
    JButton btnProximo, btnAnterior, btnCadastrar;
    int id = 1;
    private iServidor remoteCal;

    public Janela() {
        setLayout(new BorderLayout());

        add(criaPainelTextfields(), BorderLayout.CENTER);
        add(criaPainelBotoes(), BorderLayout.SOUTH);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        conectarComServidor();

        atualizaDadosNaTela();
    }

    JPanel criaPainelTextfields() {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));

        lblId = new JLabel("id:");
        painel.add(lblId);
        txtId = new JTextField(20);
        painel.add(txtId);

        lblModelo = new JLabel("Modelo:");
        painel.add(lblModelo);
        txtModelo = new JTextField(20);
        painel.add(txtModelo);

        lblAno = new JLabel("Ano:");
        painel.add(lblAno);
        txtAno = new JTextField(20);
        painel.add(txtAno);

        lblQuilometragem = new JLabel("Quilometragem:");
        painel.add(lblQuilometragem);
        txtQuilometragem = new JTextField(20);
        painel.add(txtQuilometragem);

        lblCambio = new JLabel("Cambio:");
        painel.add(lblCambio);
        txtCambio = new JTextField(20);
        painel.add(txtCambio);

        // painel.setSize(340, 300);
        return painel;
    }

    JPanel criaPainelBotoes() {
        JPanel painel = new JPanel();
        painel.setLayout(new FlowLayout(FlowLayout.CENTER));
        ActionListener escutador = criarEscutadorBotoes();
        painel.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));

        btnAnterior = new JButton("<<<");
        btnAnterior.addActionListener(escutador);
        btnAnterior.setAlignmentX(Component.LEFT_ALIGNMENT);
        painel.add(btnAnterior);

        btnProximo = new JButton(">>>");
        btnProximo.addActionListener(escutador);
        btnProximo.setAlignmentX(Component.RIGHT_ALIGNMENT);
        painel.add(btnProximo);
        
        btnCadastrar = new JButton("Cadastrar veiculo");
        btnCadastrar.addActionListener(escutador);
        btnCadastrar.setAlignmentX(Component.BOTTOM_ALIGNMENT);
        painel.add(btnCadastrar);
        // painel.setSize(800, 300);
        return painel;
    }

    ActionListener criarEscutadorBotoes() {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == btnAnterior) {
                    id--;

                } else if(e.getSource() == btnProximo){
                    id++;
                } else if(e.getSource() == btnCadastrar){                  
                    try {
                        int id = Integer.parseInt(txtId.getText());
                        String modelo = txtModelo.getText();
                        int ano = Integer.parseInt(txtAno.getText());
                        float quilometragem;
                        if(txtQuilometragem.getText().contains(",")){
                            quilometragem = Float.parseFloat(txtQuilometragem.getText().replace(',', '.'));
                        } else{
                            quilometragem = Float.parseFloat(txtQuilometragem.getText());
                        }
                        String cambio = txtCambio.getText();
                        Veiculo v = new Veiculo(id, modelo, ano, quilometragem, cambio);
                        if(remoteCal.buscarVeiculo(v.getId()) != null){
                            JOptionPane.showMessageDialog(Janela.this, "Esse id já foi cadastrado!");
                        } else{
                            remoteCal.cadastrarVeiculo(v);
                        }
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(Janela.this, "Erro: "+ ex.getMessage());
                    }
                    
                    
                }
                atualizaDadosNaTela();
            }
        };
    }

    private void conectarComServidor(){
        try {
            remoteCal = (iServidor) Naming.lookup("rmi://localhost:1098/Servidor");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: "+ e.getMessage());
        }
    }

    private void atualizaDadosNaTela() {

        Veiculo veiculo;
        try {
            veiculo = remoteCal.buscarVeiculo(id);
            if (veiculo != null) {
                txtId.setText(veiculo.getId() + "");
                txtModelo.setText(veiculo.getModelo());
                txtAno.setText(veiculo.getAno() + "");
                txtQuilometragem.setText(veiculo.getQuilometragem() + "");
                txtCambio.setText(veiculo.getCambio());
            } else {
                limpaDadosNaTela();
                JOptionPane.showMessageDialog(this, "Veiculo com id não encotrado: " + id);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: "+ e.getMessage());
        }
        
    }

    private void limpaDadosNaTela() {
        txtId.setText("");
        txtModelo.setText("");
        txtAno.setText("");
        txtQuilometragem.setText("");
        txtCambio.setText("");
    }

    public static void main(String[] args) {

        new Janela();

    }

}
