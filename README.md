# Cinema Ticket System 🎬

Sistema de gerenciamento de ingressos de cinema desenvolvido em Java com hierarquia de classes e menu interativo.

## 📋 Descrição

Este projeto implementa um sistema para comercialização de ingressos de cinema com diferentes tipos de ingressos e descontos especiais. Desenvolvido em Java JDK 21 usando Corretto.

## 🎫 Tipos de Ingressos

### 1. Ingresso Normal
- Valor total sem desconto
- Informações: nome do filme, tipo de áudio (dublado/legendado)

### 2. Meia Entrada
- 50% de desconto sobre o valor base
- Ideal para estudantes, idosos e outras categorias

### 3. Ingresso Família
- Valor multiplicado pelo número de pessoas
- 5% de desconto quando o número de pessoas é maior que 3
- Perfeito para grupos familiares

## 🚀 Funcionalidades

- ✅ Menu interativo com opções numeradas
- ✅ Criação de diferentes tipos de ingressos
- ✅ Cálculo automático de descontos
- ✅ Exibição detalhada das informações do ingresso
- ✅ Interface amigável e intuitiva
- ✅ Validação de entradas do usuário

## 🛠️ Tecnologias Utilizadas

- **Java JDK 21** (Amazon Corretto)
- **Programação Orientada a Objetos**
- **Herança e Polimorfismo**
- **Classes abstratas e métodos abstratos**
- **Scanner para entrada de dados**

## 📦 Estrutura do Projeto
CinemaTicketSystem/
├── src/
│ └── com/
│ └── cinema/
│ └── tickets/
│ ├── Ingresso.java
│ ├── IngressoNormal.java
│ ├── MeiaEntrada.java
│ ├── IngressoFamilia.java
│ └── CinemaTicketManager.java
├── README.md
└── (arquivos compilados)


### Classes Implementadas

1. **`Ingresso`** (classe abstrata)
    - Atributos: valor, nomeFilme, isDublado
    - Métodos abstratos: getValorReal()

2. **`IngressoNormal`** (herda de Ingresso)
    - Valor total sem desconto

3. **`MeiaEntrada`** (herda de Ingresso)
    - 50% de desconto

4. **`IngressoFamilia`** (herda de Ingresso)
    - Valor × número de pessoas + 5% de desconto para >3 pessoas

5. **`CinemaTicketManager`** (classe principal)
    - Menu interativo
    - Gerenciamento do sistema

## ⚙️ Como Executar

### Pré-requisitos
- Java JDK 21 (Corretto) instalado
- IntelliJ IDEA ou outro IDE Java

### Execução no IntelliJ
1. Abra o projeto no IntelliJ
2. Clique com botão direito em `CinemaTicketManager.java`
3. Selecione `Run 'CinemaTicketManager.main()'`
4. Ou use o atalho: `Ctrl+Shift+F10`

## 🎮 Como Usar

1. Execute o programa
2. Escolha uma opção do menu:
    - `1` - Criar Ingresso Normal
    - `2` - Criar Meia Entrada
    - `3` - Criar Ingresso Família
    - `4` - Sair do sistema

3. Siga as instruções para informar:
    - Nome do filme
    - Valor do ingresso
    - Tipo de áudio (dublado/legendado)
    - Número de pessoas (apenas para ingresso família)

4. Visualize os detalhes do ingresso criado

## 📊 Exemplo de Saída
=== DETALHES DO INGRESSO ===
Ingresso Família - Filme: Avatar | Dublado | Valor Base: R$ 25,00 | Pessoas: 4 | Valor Final: R$ 95,00
============================

## 👨‍💻 Desenvolvido por

[Walter Domiciano] - Sistema de Gerenciamento de Ingressos de Cinema

---

**🎭 Divirta-se no cinema!**