# Sistema HelpDesk Unitech

Um sistema simples de gerenciamento de chamados (HelpDesk) implementado em Java, demonstrando conceitos de Programação Orientada a Objetos.

## 📋 Descrição do Projeto

Este projeto implementa um sistema de HelpDesk onde usuários podem registrar chamados que são atendidos por técnicos e especialistas. O sistema demonstra vários conceitos importantes de POO como herança, polimorfismo e encapsulamento.

## 🚀 Funcionalidades

- Registro de chamados por usuários
- Atendimento de chamados por técnicos e especialistas
- Listagem de chamados do sistema
- Sistema de proteção contra "bugs" através de encapsulamento
- Diferentes níveis de resolução de chamados (técnico vs especialista)

## 🔧 Classes do Sistema

- `Sistema`: Classe principal com o método main
- `HelpDesk`: Gerencia a lista de chamados
- `Usuario`: Classe base para usuários do sistema
- `Tecnico`: Especialização de Usuario para atendimento básico
- `Especialista`: Especialização de Usuario para atendimento avançado
- `Chamado`: Representa um chamado no sistema
- `Bug`: Simula tentativas de corrupção do sistema

## 🎯 Conceitos de POO Demonstrados

1. **Herança**
   - `Tecnico` e `Especialista` herdam de `Usuario`

2. **Polimorfismo**
   - Diferentes implementações de `resolverChamado()` para técnicos e especialistas

3. **Encapsulamento**
   - Atributos privados protegidos por métodos getters
   - Demonstração de proteção contra a classe `Bug`

## 💻 Como Executar

1. Certifique-se de ter o JDK instalado em seu sistema
2. Clone este repositório
3. Compile os arquivos Java:
```bash
javac *.java
```
4. Execute o sistema:
```bash
java Sistema
```

## 🔍 Exemplo de Uso

O sistema demonstra um fluxo típico de uso:
1. Criação de usuário e registro de chamado
2. Atendimento por técnico
3. Tentativa de corrupção por bug (demonstrando encapsulamento)
4. Atendimento de chamado crítico por especialista

## 🤝 Contribuições

Contribuições são bem-vindas! Sinta-se à vontade para propor melhorias através de pull requests.

