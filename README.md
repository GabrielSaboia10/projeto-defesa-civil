# Sistema de Defesa Civil

Aplicação desktop em **Java Swing** para registrar moradores e os chamados que eles abrem na Defesa Civil (alagamento, deslizamento, risco estrutural etc.). Segue o padrão **MVC** com camada **DAO**.

## Funcionalidades

- **Cadastrar morador**: CPF e nome. Não aceita CPF repetido.
- **Cadastrar chamado**: vincula um problema e uma data a um morador já cadastrado, buscado pelo CPF.
- **Consultar por CPF**: mostra o morador e todos os chamados registrados por ele.

Os campos obrigatórios são validados no modelo. Os erros aparecem para o usuário em caixas de diálogo.

## Tecnologias

- **Java 21**
- **Java Swing** (interface gráfica)
- **MVC + DAO**
- Armazenamento **em memória** (coleções Java)

> Os dados ficam só em memória: tudo é perdido quando o programa é fechado.

## Como executar

### Eclipse

1. Clone o repositório:
   ```bash
   git clone https://github.com/GabrielSaboia10/projeto-defesa-civil.git
   ```
2. No Eclipse: **File → Import → Existing Projects into Workspace** e selecione a pasta clonada.
3. Execute a classe `controller.CtrlPrograma`.

### Linha de comando

```bash
javac -d out $(find src -name "*.java")
java -p out -m DefesaCivil_/controller.CtrlPrograma
```

## Estrutura

```
src/
├── controller/   # Controladores de cada caso de uso (CtrlPrograma é o ponto de entrada)
├── model/        # Entidades Morador e Chamado, com validações
│   └── dao/      # DaoMorador e DaoChamado (armazenamento em memória)
└── viewer/       # Janelas Swing (principal, cadastros e consulta)
```

## Fluxo de uso

1. Na janela principal, clique em **Cadastrar Morador** e informe CPF e nome.
2. Clique em **Cadastrar Chamado para Morador**, informe o CPF, o problema e a data (dd/mm/aaaa).
3. Em **Consultar por CPF**, veja o morador e o histórico de chamados.

## Autor

**Gabriel Saboia**: [GitHub](https://github.com/GabrielSaboia10) · [LinkedIn](https://www.linkedin.com/in/gabrielsaboia14)
