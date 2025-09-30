# Sistema Distribuído servidor-multi-cliente

Este projeto é uma implementação simples de um sistema de chat distribuído utilizando sockets em Java. Ele foi desenvolvido como parte da disciplina de Sistemas Distribuídos, com o objetivo de demonstrar os conceitos fundamentais de comunicação, concorrência e a arquitetura cliente-servidor.

## Funcionalidades

- **Comunicação Cliente-Servidor**: O servidor pode aceitar conexões de múltiplos clientes.
- **Concorrência**: Utiliza `threads` para gerenciar a comunicação com cada cliente de forma simultânea e independente.
- **Mensagens via Console**: A interação é feita inteiramente via terminal/console, sem a necessidade de uma interface gráfica.

## Arquitetura do Projeto

O projeto é dividido em três classes principais:

- `Server.java`: A classe principal do servidor. Ela fica em loop infinito, aguardando novas conexões de clientes.
- `Client.java`: A classe do cliente, responsável por se conectar ao servidor e enviar mensagens digitadas pelo usuário.
- `ClientHandler.java`: Uma classe que implementa `Runnable` e é executada em uma nova thread para cada cliente. Sua única responsabilidade é ler as mensagens enviadas por um cliente específico.

## Requisitos

- Java Development Kit (JDK) 8 ou superior
- Um ambiente de desenvolvimento (IDE), como Visual Studio Code, IntelliJ IDEA ou Eclipse, ou a capacidade de usar o terminal/prompt de comando.

## Como Executar

Siga os passos abaixo para compilar e executar o projeto.

1.  **Clone o repositório:**
    ```sh
    git clone <URL_DO_SEU_REPOSITÓRIO>
    ```

2.  **Navegue até o diretório do projeto:**
    ```sh
    cd <NOME_DA_PASTA_DO_PROJETO>
    ```

3.  **Compile o código:**
    ```sh
    javac Server.java Client.java ClientHandler.java
    ```
    Este comando irá gerar os arquivos `.class` necessários para a execução.

4.  **Inicie o Servidor:**
    Abra um terminal e execute o servidor. Este terminal ficará em espera por conexões.
    ```sh
    java Server
    ```

5.  **Inicie os Clientes:**
    Abra terminais adicionais (um para cada cliente que você deseja testar) e execute a classe do cliente em cada um deles.
    ```sh
    java Client
    ```

6.  **Teste a Comunicação:**
    Digite mensagens nos terminais dos clientes e observe-as aparecerem no terminal do servidor. Para desconectar um cliente, digite `sair` no terminal dele e pressione Enter.
