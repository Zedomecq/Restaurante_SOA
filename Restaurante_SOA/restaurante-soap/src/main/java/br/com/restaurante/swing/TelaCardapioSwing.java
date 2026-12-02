package br.com.restaurante.swing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.net.URL;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;
import br.com.restaurante.modelo.Prato;

public class TelaCardapioSwing extends JFrame {
    private static final long serialVersionUID = 1L;

    private CardapioPort soapClient;
    private DefaultTableModel modeloTabela;
    private JTable tabela;
    private JTextField txtNome, txtDescricao, txtPreco;

    public TelaCardapioSwing() {
        super("Restaurante SOAP - Gestao de Cardapio");
        conectarSoap();
        montarInterface();
        carregarTabela();
    }

    private void conectarSoap() {
        try {
            URL wsdl = new URL("http://localhost:8080/restaurante/cardapio?wsdl");
            QName qname = new QName("http://soap.restaurante.com.br/", "CardapioService");
            Service service = Service.create(wsdl, qname);
            soapClient = service.getPort(CardapioPort.class);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao conectar no servidor SOAP (porta 8080):\n" + e.getMessage());
        }
    }

    private void montarInterface() {
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Formulario superior
        JPanel painelForm = new JPanel(new GridLayout(4, 2, 5, 5));
        painelForm.setBorder(BorderFactory.createTitledBorder("Novo Prato"));

        painelForm.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        painelForm.add(txtNome);

        painelForm.add(new JLabel("Descricao:"));
        txtDescricao = new JTextField();
        painelForm.add(txtDescricao);

        painelForm.add(new JLabel("Preco (ex: 39.90):"));
        txtPreco = new JTextField();
        painelForm.add(txtPreco);

        JButton btnSalvar = new JButton("Cadastrar via SOAP");
        btnSalvar.addActionListener(e -> cadastrarPrato());
        painelForm.add(new JLabel());
        painelForm.add(btnSalvar);

        add(painelForm, BorderLayout.NORTH);

        // Tabela central
        modeloTabela = new DefaultTableModel(new Object[]{"ID", "Nome", "Descricao", "Preco", "Disponivel"}, 0);
        tabela = new JTable(modeloTabela);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        // Botoes inferiores
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnAtualizar = new JButton("Atualizar Lista");
        btnAtualizar.addActionListener(e -> carregarTabela());

        JButton btnRemover = new JButton("Remover Selecionado");
        btnRemover.addActionListener(e -> removerSelecionado());

        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnRemover);
        add(painelBotoes, BorderLayout.SOUTH);
    }

    private void carregarTabela() {
        if (soapClient == null) return;
        try {
            modeloTabela.setRowCount(0);
            List<Prato> pratos = soapClient.listarCardapio();
            for (Prato p : pratos) {
                modeloTabela.addRow(new Object[]{p.getId(), p.getNome(), p.getDescricao(), p.getPreco(), p.getDisponivel()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao listar pratos: " + e.getMessage());
        }
    }

    private void cadastrarPrato() {
        try {
            String nome = txtNome.getText();
            String desc = txtDescricao.getText();
            BigDecimal preco = new BigDecimal(txtPreco.getText().replace(",", "."));

            soapClient.cadastrarPrato(nome, desc, preco);
            txtNome.setText("");
            txtDescricao.setText("");
            txtPreco.setText("");
            carregarTabela();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar: " + e.getMessage());
        }
    }

    private void removerSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um prato na tabela.");
            return;
        }
        try {
            Long id = Long.valueOf(modeloTabela.getValueAt(linha, 0).toString());
            soapClient.removerPrato(id);
            carregarTabela();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao remover: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaCardapioSwing().setVisible(true));
    }
}