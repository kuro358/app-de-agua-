💧 Alerta de Água (PC user)

um ALerta rodando em segundo plano com aviso de agua 

---

 Funcionalidades

-  Configuração Dinâmica de Tempo**: Seleção de intervalo de tempo personalizável via menu suspenso (`TimeUnit`).
-  Áudio Nativo do Windows**: Dispara o som nativo de alerta do sistema (`win.sound.hand` via `java.awt.Toolkit`).
-  Efeito de Tremor na Tela (Window Shake)**: Animação visual em `Thread` paralela que sacode a janela na tela para chamar a atenção.
-  Always on Top**: A janela do alarme pula por cima de qualquer outro programa aberto no Windows (`setAlwaysOnTop`).
-  Loop Inteligente de Metas**: 
  - Se você apertar **NÃO** na meta: ele aguarda o intervalo configurado e toca/treme novamente.
  - Se você apertar **SIM** na meta: ele parabeniza e encerra a execução (`break`).
-  Executável Portátil**: Pode ser executado em segundo plano com `javaw` sem manter janela de terminal aberta.

---

  Tecnologias e Conceitos de Java Aplicados

- **Java Swing & AWT**: `JDialog`, `JOptionPane`, `Toolkit`.
- **Concorrência e Threads**: `Thread`, `Runnable`, `Thread.sleep()`.
- **Manipulação de Tempo**: `java.util.concurrent.TimeUnit`.
- **Controle de Fluxo**: Laço de repetição `while (true)`, condicionais `if / else`, `break`.
- **Tipos de Dados e Coleções**: Arrays (`Integer[]`), Type Casting `(Integer)`.
- **Empacotamento Executável**: Ferramenta `jar` e inicializador em lote (`.bat`).

---

 Como Executar o Projeto

Pré-requisitos
- Ter o **Java JDK** (versão 17 ou superior) instalado.

1. Compilar o Código
```bash
javac -d bin src/Main.java
```

2. Executar pelo Terminal
```bash
java -cp bin Main
```

3. Gerar o Arquivo Executável (.jar)
```bash
jar cfe AppDeAgua.jar Main -C bin .
```

4. Executar em Segundo Plano no Windows
Dê dois cliques no arquivo `IniciarAlarme.bat` ou rode:
```bash
javaw -jar AppDeAgua.jar
```

---

## 👤 Kuro358 com auxilio da antigravity
Desenvolvido durante os estudos práticos de Programação em Java.
