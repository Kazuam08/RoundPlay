package interfacegrafica;

import controle.Partida;
import modelo.Jogador;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaPrincipal extends JFrame {
    private final Partida partida;

    private JTextField campoNome;
    private JTable tabelaJogadores;
    private DefaultTableModel modeloTabela;
    private JLabel labelStatus;
    private JLabel labelAtual;
    private JLabel labelQuantidade;
    private JLabel labelTurnos;
    private JTextArea areaHistorico;

    private JButton botaoAdicionar;
    private JButton botaoRemover;
    private JButton botaoIniciar;
    private JButton botaoProximo;
    private JButton botaoEncerrar;

    public TelaPrincipal() {
        partida = new Partida();

        setTitle("RoundPlay - Gerenciador de Turnos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setMinimumSize(new Dimension(760, 560));
        setLocationRelativeTo(null);

        montarInterface();
        atualizarTela();
    }

    private void montarInterface() {
        JPanel principal = new JPanel(new BorderLayout(12, 12));
        principal.setBorder(new EmptyBorder(16, 16, 16, 16));
        principal.setBackground(new Color(242, 245, 249));
        setContentPane(principal);

        principal.add(criarCabecalho(), BorderLayout.NORTH);
        principal.add(criarConteudo(), BorderLayout.CENTER);
        principal.add(criarRodape(), BorderLayout.SOUTH);
    }

    private JPanel criarCabecalho() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setOpaque(false);

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);

        JLabel titulo = new JLabel("ROUNDPLAY");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 26));
        titulo.setForeground(new Color(35, 49, 66));

        JLabel subtitulo = new JLabel("Distribuição rotativa de turnos");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(100, 112, 125));

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(4));
        textos.add(subtitulo);

        labelStatus = new JLabel("Aguardando partida");
        labelStatus.setFont(new Font("SansSerif", Font.BOLD, 13));
        labelStatus.setForeground(new Color(90, 100, 110));

        painel.add(textos, BorderLayout.WEST);
        painel.add(labelStatus, BorderLayout.EAST);
        return painel;
    }

    private JPanel criarConteudo() {
        JPanel painel = new JPanel(new BorderLayout(12, 12));
        painel.setOpaque(false);

        JPanel superior = new JPanel(new GridLayout(1, 2, 12, 0));
        superior.setOpaque(false);
        superior.add(criarPainelTurno());
        superior.add(criarPainelCadastro());

        JPanel inferior = new JPanel(new GridLayout(1, 2, 12, 0));
        inferior.setOpaque(false);
        inferior.add(criarPainelJogadores());
        inferior.add(criarPainelHistorico());

        painel.add(superior, BorderLayout.NORTH);
        painel.add(inferior, BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarCartao(String titulo) {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        painel.setBackground(Color.WHITE);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 232)),
                new EmptyBorder(12, 12, 12, 12)
        ));

        JLabel label = new JLabel(titulo);
        label.setFont(new Font("SansSerif", Font.BOLD, 15));
        label.setForeground(new Color(45, 57, 72));
        painel.add(label, BorderLayout.NORTH);

        return painel;
    }

    private JPanel criarPainelTurno() {
        JPanel painel = criarCartao("Turno atual");

        JPanel centro = new JPanel();
        centro.setLayout(new BoxLayout(centro, BoxLayout.Y_AXIS));
        centro.setOpaque(false);

        labelAtual = new JLabel("Nenhum jogador");
        labelAtual.setFont(new Font("SansSerif", Font.BOLD, 23));
        labelAtual.setForeground(new Color(28, 145, 92));

        JPanel indicadores = new JPanel(new GridLayout(1, 2, 8, 0));
        indicadores.setOpaque(false);

        labelQuantidade = new JLabel("Jogadores: 0");
        labelTurnos = new JLabel("Avanços: 0");

        indicadores.add(labelQuantidade);
        indicadores.add(labelTurnos);

        centro.add(labelAtual);
        centro.add(Box.createVerticalStrut(12));
        centro.add(indicadores);

        painel.add(centro, BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarPainelCadastro() {
        JPanel painel = criarCartao("Gerenciar participantes");

        JPanel conteudo = new JPanel(new BorderLayout(6, 8));
        conteudo.setOpaque(false);

        campoNome = new JTextField();
        campoNome.setFont(new Font("SansSerif", Font.PLAIN, 14));
        campoNome.setToolTipText("Digite o nome do jogador");

        botaoAdicionar = criarBotao("Adicionar", new Color(37, 130, 91));
        botaoRemover = criarBotao("Remover selecionado", new Color(184, 75, 75));

        JPanel botoes = new JPanel(new GridLayout(1, 2, 6, 0));
        botoes.setOpaque(false);
        botoes.add(botaoAdicionar);
        botoes.add(botaoRemover);

        conteudo.add(campoNome, BorderLayout.CENTER);
        conteudo.add(botoes, BorderLayout.SOUTH);

        botaoAdicionar.addActionListener(e -> adicionarJogador());
        botaoRemover.addActionListener(e -> removerJogador());

        painel.add(conteudo, BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarPainelJogadores() {
        JPanel painel = criarCartao("Ordem dos participantes");

        modeloTabela = new DefaultTableModel(
                new Object[]{"Posição", "Jogador", "Situação"}, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };

        tabelaJogadores = new JTable(modeloTabela);
        tabelaJogadores.setRowHeight(28);
        tabelaJogadores.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabelaJogadores.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tabelaJogadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        painel.add(new JScrollPane(tabelaJogadores), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarPainelHistorico() {
        JPanel painel = criarCartao("Histórico e percurso circular");

        areaHistorico = new JTextArea();
        areaHistorico.setEditable(false);
        areaHistorico.setLineWrap(true);
        areaHistorico.setWrapStyleWord(true);
        areaHistorico.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaHistorico.setText("O histórico da partida aparecerá aqui.");

        painel.add(new JScrollPane(areaHistorico), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarRodape() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        painel.setOpaque(false);

        botaoIniciar = criarBotao("Iniciar partida", new Color(48, 105, 170));
        botaoProximo = criarBotao("Próximo turno", new Color(37, 130, 91));
        botaoEncerrar = criarBotao("Encerrar partida", new Color(184, 75, 75));

        botaoIniciar.addActionListener(e -> iniciarPartida());
        botaoProximo.addActionListener(e -> avancarTurno());
        botaoEncerrar.addActionListener(e -> encerrarPartida());

        painel.add(botaoIniciar);
        painel.add(botaoProximo);
        painel.add(botaoEncerrar);
        return painel;
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("SansSerif", Font.BOLD, 12));
        botao.setForeground(Color.BLACK);
        botao.setBackground(cor);
        botao.setFocusPainted(false);
        botao.setBorder(new EmptyBorder(9, 12, 9, 12));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private void adicionarJogador() {
        String nome = campoNome.getText();

        if (nome == null || nome.trim().isEmpty()) {
            mostrarErro("Digite o nome do jogador.");
            campoNome.requestFocus();
            return;
        }

        if (!partida.adicionarJogador(nome)) {
            mostrarErro("Não foi possível adicionar. Verifique se o nome já existe.");
            return;
        }

        campoNome.setText("");
        registrar("Jogador adicionado: " + nome.trim());
        atualizarTela();
        mostrarMensagem("Jogador adicionado com sucesso.");
    }

    private void removerJogador() {
        int linha = tabelaJogadores.getSelectedRow();

        if (linha < 0) {
            mostrarErro("Selecione um jogador na tabela para removê-lo.");
            return;
        }

        String nome = String.valueOf(modeloTabela.getValueAt(linha, 1));

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja remover " + nome + "?",
                "Confirmar remoção",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        if (partida.removerJogador(nome)) {
            registrar("Jogador removido: " + nome);
            atualizarTela();
            mostrarMensagem("Jogador removido com sucesso.");
        } else {
            mostrarErro("Não foi possível remover o jogador.");
        }
    }

    private void iniciarPartida() {
        if (partida.isEmAndamento()) {
            mostrarErro("A partida já está em andamento.");
            return;
        }

        if (!partida.iniciarPartida()) {
            mostrarErro("Cadastre pelo menos um jogador antes de iniciar.");
            return;
        }

        registrar("Partida iniciada. Primeiro jogador: "
                + partida.getJogadorAtual().getNome());
        atualizarTela();
        mostrarMensagem("Partida iniciada!");
    }

    private void avancarTurno() {
        if (!partida.isEmAndamento()) {
            mostrarErro("Inicie uma partida antes de avançar os turnos.");
            return;
        }

        Jogador anterior = partida.getJogadorAtual();
        Jogador proximo = partida.proximoTurno();

        if (proximo == null) {
            mostrarErro("Não foi possível avançar o turno.");
            return;
        }

        registrar("Turno: " + anterior.getNome() + " -> " + proximo.getNome());
        atualizarTela();
    }

    private void encerrarPartida() {
        if (!partida.encerrarPartida()) {
            mostrarErro("Não existe uma partida em andamento.");
            return;
        }

        registrar("Partida encerrada.");
        atualizarTela();
        mostrarMensagem("Partida encerrada.");
    }

    private void atualizarTela() {
        modeloTabela.setRowCount(0);

        Jogador[] jogadores = partida.getJogadores();
        Jogador atual = partida.getJogadorAtual();

        for (int i = 0; i < jogadores.length; i++) {
            String situacao = "Aguardando";

            if (atual != null && jogadores[i] == atual) {
                situacao = "VEZ ATUAL";
            }

            modeloTabela.addRow(new Object[]{
                    i + 1,
                    jogadores[i].getNome(),
                    situacao
            });
        }

        labelQuantidade.setText("Jogadores: " + partida.getQuantidadeJogadores());
        labelTurnos.setText("Avanços: " + partida.getTurnosAvancados());

        if (atual == null) {
            labelAtual.setText("Nenhum jogador");
        } else {
            labelAtual.setText(atual.getNome());
        }

        if (partida.isEmAndamento()) {
            labelStatus.setText("Partida em andamento");
            labelStatus.setForeground(new Color(28, 145, 92));
        } else {
            labelStatus.setText("Aguardando partida");
            labelStatus.setForeground(new Color(100, 112, 125));
        }

        botaoProximo.setEnabled(partida.isEmAndamento());
        botaoEncerrar.setEnabled(partida.isEmAndamento());
        botaoIniciar.setEnabled(!partida.isEmAndamento()
                && partida.getQuantidadeJogadores() > 0);

        if (partida.getQuantidadeJogadores() == 0) {
            botaoIniciar.setEnabled(false);
        }

        if (!partida.verificarIntegridade()) {
            registrar("ATENÇÃO: foi detectado um problema na integridade da lista.");
        }
    }

    private void registrar(String mensagem) {
        if (areaHistorico.getText().equals("O histórico da partida aparecerá aqui.")) {
            areaHistorico.setText("");
        }

        areaHistorico.append(mensagem + "\n");

        if (partida.getQuantidadeJogadores() > 0) {
            areaHistorico.append("Ciclo: " + partida.getPercursoCiclo() + "\n");
        }

        areaHistorico.append("----------------------------------------\n");
        areaHistorico.setCaretPosition(areaHistorico.getDocument().getLength());
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    private void mostrarMensagem(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "RoundPlay", JOptionPane.INFORMATION_MESSAGE);
    }
}
