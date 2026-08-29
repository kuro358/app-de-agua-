import java.awt.Toolkit;
import java.util.concurrent.TimeUnit;
import javax.swing.JDialog;
import javax.swing.JOptionPane;


public class Main {
    public static void main(String[]args) {

        Integer[] opcoeshoras = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};


        int horas = (Integer) JOptionPane.showInputDialog(
            null,
            "CONFIGURAÇÃO  DO ALARME/nESCOLHA O TIME DO ARLAME DE AGUA",
            "Tempo de Alarme",
            JOptionPane.QUESTION_MESSAGE, 
            null,
            opcoeshoras,
            opcoeshoras[1] 

        );

        JOptionPane.showMessageDialog(
            null,
            "Alarme ativado com sucesso!\nVocê será lembrado a cada " + horas + " hora(s).",
            "Configuração Concluída",
            JOptionPane.INFORMATION_MESSAGE
        );


        while (true) {

    // 1. Criamos o objeto optionPane com a mensagem
    JOptionPane optionPane = new JOptionPane(
        "Vamos Beber agua zé mane",
        JOptionPane.WARNING_MESSAGE
    );
    


// 2. Cria a janela JDialog baseada no JOptionPane
JDialog dialog = optionPane.createDialog("ALERTA DE AGUA!");
dialog.setAlwaysOnTop(true); // Mantém a janela sempre no topo

// 3. Thread em segundo plano para fazer a janela TREMER
new Thread(() -> {
     try {
        Runnable som= (Runnable) Toolkit.getDefaultToolkit().getDesktopProperty("win.sound.hand");
        if (som !=null) {
        som.run();
        }

        Thread.sleep(200); 
        int x = dialog.getX();
        int y = dialog.getY();

        // Move a janela para os lados 10 vezes rapidinho
        for (int i = 0; i <10; i++) {
            dialog.setLocation(x +15,y);
            Thread.sleep(25);
            dialog.setLocation(x -15,y);
            Thread.sleep(25);

        }   
        dialog.setLocation(x,y); // Volta para a posição original
    }catch (Exception e) {
        
    }
}).start();

// 4. Exibe a janela na tela (com o efeito rodando)
dialog.setVisible(true);

// 2. Pergunta com botões SIM / NÃO se já bateu a meta de hoje
int resposta = JOptionPane.showConfirmDialog(
    null,
     "Você já bateu a sua meta diária de água hoje de 2 litros?",
     "Meta de agua diaria",
     JOptionPane.YES_NO_OPTION
);

// 3. Lógica de decisão (if / else)
    if (resposta == JOptionPane.YES_OPTION) {
        JOptionPane.showMessageDialog(
            null,
            "boa carai, continue assim",
            "Meta BATIDA",
            JOptionPane.INFORMATION_MESSAGE

        );

        break;


    } else {
        JOptionPane.showMessageDialog(
            null,
            "Bora beber agua zé mane, falta pouco para bater a meta",
            "Meta não batida",
            JOptionPane.INFORMATION_MESSAGE
        );

        try {
            TimeUnit.HOURS.sleep(horas);

        }catch (Exception e) {
            
        }
    }
}


}

}


    