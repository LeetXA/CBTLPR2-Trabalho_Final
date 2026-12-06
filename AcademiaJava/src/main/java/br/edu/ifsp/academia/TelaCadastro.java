package br.edu.ifsp.academia;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.*;
import java.awt.*;
import java.sql.SQLException;

/**
 * Interface gráfica para cadastro de alunos.
 * Restringe o formato digitado nos campos, sem aplicar regras de consistência
 * ou regras de negócio aos dados cadastrados.
 */
public class TelaCadastro extends JFrame {
    private final JTextField campoNome = new JTextField(22);
    private final JTextField campoIdade = new JTextField(22);
    private final JTextField campoPeso = new JTextField(22);
    private final JTextField campoAltura = new JTextField(22);
    private final JTextField campoObjetivo = new JTextField(22);
    private final AlunoDAO alunoDAO = new AlunoDAO();

    public TelaCadastro() {
        setTitle("Cadastro de Alunos - Academia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(570, 430);
        setMinimumSize(new Dimension(520, 400));
        setLocationRelativeTo(null);

        configurarRestricoesDosCampos();
        montarTela();
    }

    private void configurarRestricoesDosCampos() {
        // Nome: permite letras (inclusive acentuadas), espaços, hífen e apóstrofo.
        ((AbstractDocument) campoNome.getDocument()).setDocumentFilter(
            new FiltroTexto("[\\p{L} '-]"));

        // Idade: somente algarismos, com no máximo 3 dígitos.
        ((AbstractDocument) campoIdade.getDocument()).setDocumentFilter(
            new FiltroTexto("[0-9]", 3));

        // Peso e altura: números e, opcionalmente, uma casa decimal
        // separada por ponto ou vírgula. Não limita valores máximos.
        ((AbstractDocument) campoPeso.getDocument()).setDocumentFilter(
            new FiltroDecimal());
        ((AbstractDocument) campoAltura.getDocument()).setDocumentFilter(
            new FiltroDecimal());
        // Objetivo permanece como texto livre.
    }

    private void montarTela() {
        JPanel principal = new JPanel(new BorderLayout(12, 12));
        principal.setBorder(new EmptyBorder(22, 28, 22, 28));
        principal.setBackground(new Color(245, 247, 250));

        JLabel titulo = new JLabel("Cadastro de Aluno", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setForeground(new Color(31, 55, 80));
        JLabel subtitulo = new JLabel("Academia | Sistema de registro", SwingConstants.CENTER);
        subtitulo.setForeground(new Color(95, 108, 120));

        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 2, 2));
        cabecalho.setOpaque(false);
        cabecalho.add(titulo);
        cabecalho.add(subtitulo);
        principal.add(cabecalho, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 226, 232)),
            new EmptyBorder(18, 20, 18, 20)));
        adicionarCampo(formulario, "Nome:", campoNome, 0);
        adicionarCampo(formulario, "Idade:", campoIdade, 1);
        adicionarCampo(formulario, "Peso (kg):", campoPeso, 2);
        adicionarCampo(formulario, "Altura (m):", campoAltura, 3);
        adicionarCampo(formulario, "Objetivo:", campoObjetivo, 4);
        principal.add(formulario, BorderLayout.CENTER);

        JPanel botoes = new JPanel(new GridLayout(1, 4, 9, 0));
        botoes.setOpaque(false);
        JButton incluir = criarBotao("Incluir", new Color(34, 117, 82));
        JButton limpar = criarBotao("Limpar", new Color(90, 105, 120));
        JButton json = criarBotao("Apresenta Dados", new Color(43, 102, 160));
        JButton sair = criarBotao("Sair", new Color(160, 65, 65));

        incluir.addActionListener(e -> incluirAluno());
        limpar.addActionListener(e -> limparCampos());
        json.addActionListener(e -> apresentarDados());
        sair.addActionListener(e -> sair());

        botoes.add(incluir);
        botoes.add(limpar);
        botoes.add(json);
        botoes.add(sair);
        principal.add(botoes, BorderLayout.SOUTH);
        setContentPane(principal);
    }

    private void adicionarCampo(JPanel painel, String texto, JTextField campo, int linha) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 4, 7, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        gbc.gridy = linha;
        JLabel label = new JLabel(texto);
        label.setFont(new Font("SansSerif", Font.BOLD, 14));
        painel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        campo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(280, 32));
        painel.add(campo, gbc);
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("SansSerif", Font.BOLD, 12));
        botao.setForeground(Color.BLACK);
        botao.setBackground(cor);
        botao.setFocusPainted(false);
        botao.setBorder(new EmptyBorder(10, 8, 10, 8));
        botao.setOpaque(true);
        return botao;
    }

    private Aluno obterAlunoDoFormulario() {
        String nome = campoNome.getText().trim();
        String idadeTexto = campoIdade.getText().trim();
        String pesoTexto = campoPeso.getText().trim();
        String alturaTexto = campoAltura.getText().trim();
        String objetivo = campoObjetivo.getText().trim();

        // Os cinco campos são obrigatórios conforme o enunciado.
        if (nome.isEmpty() || idadeTexto.isEmpty() || pesoTexto.isEmpty()
                || alturaTexto.isEmpty() || objetivo.isEmpty()) {
            throw new IllegalArgumentException("Preencha todos os campos antes de continuar.");
        }

        int idade = Integer.parseInt(idadeTexto);
        float peso = Float.parseFloat(pesoTexto.replace(",", "."));
        float altura = Float.parseFloat(alturaTexto.replace(",", "."));

        return new Aluno(nome, idade, peso, altura, objetivo);
    }

    private void incluirAluno() {
    try {
        Aluno aluno = obterAlunoDoFormulario();
        alunoDAO.inserir(aluno);

        JOptionPane.showMessageDialog(this,
            "Aluno incluído no banco de dados com sucesso!",
            "Cadastro realizado",
            JOptionPane.INFORMATION_MESSAGE);

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
            "Confira os campos numéricos. Idade deve ser inteira; peso e altura devem ser números.",
            "Dados inválidos",
            JOptionPane.ERROR_MESSAGE);

    } catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(this,
            ex.getMessage(),
            "Verifique os dados",
            JOptionPane.WARNING_MESSAGE);

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
            "Erro ao gravar no banco de dados:\n" + ex.getMessage(),
            "Erro",
            JOptionPane.ERROR_MESSAGE);
    }
}

private void apresentarDados() {
    try {
        Aluno aluno = obterAlunoDoFormulario();

        JTextArea area = new JTextArea(
            JsonUtil.alunoParaJson(aluno), 10, 34);

        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        area.setEditable(false);

        JOptionPane.showMessageDialog(this,
            new JScrollPane(area),
            "Dados do aluno em JSON",
            JOptionPane.INFORMATION_MESSAGE);

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
            "Preencha os campos numéricos corretamente para gerar o JSON.",
            "Dados inválidos",
            JOptionPane.ERROR_MESSAGE);

    } catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(this,
            ex.getMessage(),
            "Verifique os dados",
            JOptionPane.WARNING_MESSAGE);
    }
}

    private void limparCampos() {
        campoNome.setText("");
        campoIdade.setText("");
        campoPeso.setText("");
        campoAltura.setText("");
        campoObjetivo.setText("");
        campoNome.requestFocus();
    }

    private void sair() {
        int resposta = JOptionPane.showConfirmDialog(this, "Deseja realmente sair?",
            "Confirmar saída", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }

    /**
     * Filtro reutilizável para aceitar apenas caracteres permitidos.
     * O limite é usado no campo idade; zero significa sem limite adicional.
     */
    private static class FiltroTexto extends DocumentFilter {
        private final String caracteresPermitidos;
        private final int limite;

        FiltroTexto(String caracteresPermitidos) {
            this(caracteresPermitidos, 0);
        }

        FiltroTexto(String caracteresPermitidos, int limite) {
            this.caracteresPermitidos = caracteresPermitidos;
            this.limite = limite;
        }

        private boolean entradaPermitida(String textoCompleto) {
            return textoCompleto.matches("(?:" + caracteresPermitidos + ")*")
                && (limite == 0 || textoCompleto.length() <= limite);
        }

        @Override
        public void insertString(FilterBypass fb, int offset, String string,
                                 AttributeSet attr) throws BadLocationException {
            if (string == null) return;
            String atual = fb.getDocument().getText(0, fb.getDocument().getLength());
            String novo = atual.substring(0, offset) + string + atual.substring(offset);
            if (entradaPermitida(novo)) super.insertString(fb, offset, string, attr);
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text,
                            AttributeSet attrs) throws BadLocationException {
            String atual = fb.getDocument().getText(0, fb.getDocument().getLength());
            String inserido = text == null ? "" : text;
            String novo = atual.substring(0, offset) + inserido
                + atual.substring(offset + length);
            if (entradaPermitida(novo)) super.replace(fb, offset, length, text, attrs);
        }
    }

    /**
     * Permite apenas dígitos e um separador decimal (ponto ou vírgula).
     * Permite campo temporariamente vazio durante a digitação.
     */
    private static class FiltroDecimal extends DocumentFilter {
        private boolean entradaPermitida(String texto) {
            return texto.matches("[0-9]*([.,][0-9]*)?");
        }

        @Override
        public void insertString(FilterBypass fb, int offset, String string,
                                 AttributeSet attr) throws BadLocationException {
            if (string == null) return;
            String atual = fb.getDocument().getText(0, fb.getDocument().getLength());
            String novo = atual.substring(0, offset) + string + atual.substring(offset);
            if (entradaPermitida(novo)) super.insertString(fb, offset, string, attr);
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text,
                            AttributeSet attrs) throws BadLocationException {
            String atual = fb.getDocument().getText(0, fb.getDocument().getLength());
            String inserido = text == null ? "" : text;
            String novo = atual.substring(0, offset) + inserido
                + atual.substring(offset + length);
            if (entradaPermitida(novo)) super.replace(fb, offset, length, text, attrs);
        }
    }
}
