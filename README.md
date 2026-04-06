# ☕ Java Swing Estudos Iniciais: Tela de Login Simples

> **Aviso:** Este é um projeto inicial de estudos acadêmicos e práticos. O objetivo central é compreender os fundamentos de criação de Interfaces Gráficas de Usuário (GUI) e a manipulação de eventos na linguagem Java utilizando a API Swing.

## 📚 Sobre o Projeto

Este repositório contém uma aplicação desktop introdutória. O código renderiza uma janela de login básica, capturando as credenciais inseridas pelo usuário e processando esses dados (neste escopo inicial, exibindo-os no console) ao acionar o botão de ação.

Do ponto de vista arquitetural e acadêmico, o projeto explora o **Posicionamento Absoluto de Componentes (Absolute Positioning)** e a **Escuta de Eventos (Event Listening)**.

## 🛠️ Tecnologias e Conceitos Aplicados

* **Linguagem:** Java
* **APIs Nativas:** `javax.swing.*` e `java.awt.event.*`
* **Componentes de Interface (Views):**
* `JFrame`: Contêiner principal que hospeda a janela e define o ciclo de vida da aplicação (`EXIT_ON_CLOSE`).
* `JLabel`: Rótulos para exibição de texto estático.
* `JTextField`: Componente para entrada de dados em texto plano.
* `JPasswordField`: Componente seguro para entrada de senhas (mascara os caracteres).
* `JButton`: Componente de interação para o disparo de ações.
* **Lógica de Interação:** Implementação da interface `ActionListener` para capturar e tratar o clique do botão.

## 🚀 Como Compilar e Executar

**Pré-requisitos:** É necessário possuir o Java Development Kit (JDK) instalado no seu ambiente.

1. Clone o repositório ou efetue o download do arquivo `SwingFirst.java`.
2. Abra o terminal de comando e navegue até o diretório onde o arquivo está localizado.
3. Compile o código-fonte executando:

   ```bash
   javac SwingFirst.java
