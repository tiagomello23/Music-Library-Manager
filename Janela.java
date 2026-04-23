import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class Janela extends JFrame
{
    JLabel livraria, titulo, midia, diretor, dataLancamento, distribuidor, versao, plataforma;
    JTextField tituloText, midiaText, diretorText, dataLancamentoText, distribuidorText, versaoText, plataformaText;
    JRadioButton filmeButton, softwareButton;
    JButton adicionar, limpar;
    public List<Gravacao> gravacoes = new ArrayList<>();
    private int numCatalogo = 0;
    

    public Janela(String tituloJanela) throws HeadlessException
    {
        super(tituloJanela);
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel midiaPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel radioButtonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel directorPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel dataLancamentoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel distribuidorPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel versionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel platformPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel buttonsPanel = new JPanel(new GridLayout(1, 2));

        PanelsManager(headerPanel, titlePanel, midiaPanel, radioButtonsPanel, directorPanel, dataLancamentoPanel, distribuidorPanel, versionPanel, platformPanel, buttonsPanel);

        mainPanel.add(headerPanel);
        mainPanel.add(titlePanel);
        mainPanel.add(midiaPanel);
        mainPanel.add(radioButtonsPanel);
        mainPanel.add(directorPanel);
        mainPanel.add(dataLancamentoPanel);
        mainPanel.add(distribuidorPanel);
        mainPanel.add(versionPanel);
        mainPanel.add(platformPanel);
        mainPanel.add(buttonsPanel);
        this.getContentPane().add(mainPanel);

        ItemsHandler handler = new ItemsHandler();

        softwareButton.addActionListener(handler);
        filmeButton.addActionListener(handler);
        adicionar.addActionListener(handler);
        limpar.addActionListener(handler);

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e){
                FileManager fm = new FileManager();

                for(Gravacao g : gravacoes)
                {
                    fm.WriteFile("Biblioteca.txt", g.toString());
                }
            }
        });
    }

    private class ItemsHandler implements ActionListener
    {
        @Override
        public void actionPerformed(ActionEvent e)
        {
            if(filmeButton.isSelected() && softwareButton.isSelected())
            {
                if(e.getSource() == softwareButton)
                {
                    filmeButton.setSelected(false);
                }else if(e.getSource() == filmeButton)
                {
                    softwareButton.setSelected(false);
                }
            }

            if(e.getSource() == adicionar && filmeButton.isSelected())
            {
                String[] dates = null;
                if(dataLancamentoText.getText().contains("/"))
                {
                    dates = dataLancamentoText.getText().split("/");
                }else if(dataLancamentoText.getText().contains("-"))
                {
                    dates = dataLancamentoText.getText().split("-");
                }

                numCatalogo++;
                gravacoes.add(new Filme(numCatalogo, 1, tituloText.getText(), midiaText.getText(), diretorText.getText(), Integer.parseInt(dates[0]), Integer.parseInt(dates[1]), Integer.parseInt(dates[2]), distribuidorText.getText()));
            }else if(e.getSource() == adicionar && softwareButton.isSelected())
            {
                numCatalogo++;
                gravacoes.add(new Software(numCatalogo, 1, tituloText.getText(), midiaText.getText(), Integer.parseInt(versaoText.getText()), plataformaText.getText()));
            }

            if(e.getSource() == limpar)
            {
                tituloText.setText("");
                midiaText.setText("");
                diretorText.setText("");
                dataLancamentoText.setText("");
                distribuidorText.setText("");
                versaoText.setText("");
                plataformaText.setText("");
            }
        }
    }

    public void PanelsManager(JPanel headerPanel,JPanel titlePanel,JPanel midiaPanel,JPanel radioButtonsPanel,JPanel directorPanel,JPanel dataLancamentoPanel,JPanel distribuidorPanel,JPanel versionPanel,JPanel platformPanel,JPanel buttonsPanel)
    {
        livraria = new JLabel("Livraria");
        livraria.setAlignmentX(Component.CENTER_ALIGNMENT);
        livraria.setFont(new Font("Arial", Font.BOLD, 24));
        headerPanel.add(livraria);

        titulo = new JLabel("Título ");
        titulo.setFont(new Font("Arial", Font.PLAIN, 16));
        tituloText = new JTextField(20);
        tituloText.setFont(new Font("Arial", Font.PLAIN, 16));
        titlePanel.add(titulo);
        titlePanel.add(tituloText);

        midia = new JLabel("Midia ");
        midia.setFont(new Font("Arial", Font.PLAIN, 16));
        midiaText = new JTextField(20);
        midiaText.setFont(new Font("Arial", Font.PLAIN, 16));
        midiaPanel.add(midia);
        midiaPanel.add(midiaText);

        filmeButton = new JRadioButton("Filme");
        filmeButton.setFont(new Font("Arial", Font.BOLD, 16));
        softwareButton = new JRadioButton("Software");
        softwareButton.setFont(new Font("Arial", Font.BOLD, 16));
        radioButtonsPanel.add(filmeButton);
        radioButtonsPanel.add(softwareButton);

        diretor = new JLabel("Diretor ");
        diretor.setFont(new Font("Arial", Font.PLAIN, 16));
        diretorText = new JTextField(20);
        diretorText.setFont(new Font("Arial", Font.PLAIN, 16));
        directorPanel.add(diretor); directorPanel.add(diretorText);

        dataLancamento = new JLabel("Data de Lançamento ");
        dataLancamento.setFont(new Font("Arial", Font.PLAIN, 16));
        dataLancamentoText = new JTextField(20);
        dataLancamentoText.setFont(new Font("Arial", Font.PLAIN, 16));
        dataLancamentoPanel.add(dataLancamento); dataLancamentoPanel.add(dataLancamentoText);

        distribuidor = new JLabel("Distribuidor ");
        distribuidor.setFont(new Font("Arial", Font.PLAIN, 16));
        distribuidorText = new JTextField(20);
        distribuidorText.setFont(new Font("Arial", Font.PLAIN, 16));
        distribuidorPanel.add(distribuidor); distribuidorPanel.add(distribuidorText);

        versao = new JLabel("Versão ");
        versao.setFont(new Font("Arial", Font.PLAIN, 16));
        versaoText = new JTextField(20);
        versaoText.setFont(new Font("Arial", Font.PLAIN, 16));
        versionPanel.add(versao); versionPanel.add(versaoText);

        plataforma = new JLabel("Plataforma ");
        plataforma.setFont(new Font("Arial", Font.PLAIN, 16));
        plataformaText = new JTextField(20);
        plataformaText.setFont(new Font("Arial", Font.PLAIN, 16));
        platformPanel.add(plataforma); platformPanel.add(plataformaText);

        adicionar = new JButton("Adicionar");
        limpar = new JButton("Limpar");
        buttonsPanel.add(adicionar); buttonsPanel.add(limpar);
    }
}