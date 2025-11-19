# Portal de RH - Sistema de Registro de Ponto

[![Java](https://img.shields.io/badge/Java-8%2B-orange.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![Status](https://img.shields.io/badge/status-Active-success.svg)]()

Sistema de gerenciamento de registros de ponto para funcionários, desenvolvido em Java puro com foco em Programação Orientada a Objetos (POO).

---

## Índice

- [Sobre o Projeto](#sobre-o-projeto)
- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Pré-requisitos](#pré-requisitos)
- [Como Executar](#como-executar)
- [Regras de Negócio](#regras-de-negócio)
- [Exemplos de Uso](#exemplos-de-uso)
- [Arquitetura](#arquitetura)


---

## Sobre o Projeto

O **Portal de RH** é uma aplicação console que simula um sistema real de recursos humanos para registro e gerenciamento de horas trabalhadas por funcionários. O projeto foi desenvolvido como exercício prático de POO, aplicando conceitos como:

- Herança e Polimorfismo
- Classes Abstratas
- Enumerações (Enums)
- Encapsulamento
- Separação de Responsabilidades
- Padrão Factory (simplificado)
- Padrão Repository

---

## Funcionalidades

### Gerenciamento de Funcionários
- Cadastrar funcionários (5 tipos diferentes)
- Listar todos os funcionários cadastrados
- Buscar funcionário por ID
- Remover funcionário do sistema

### Registro de Ponto
- Registrar horário de entrada e saída
- Cálculo automático de horas trabalhadas
- Cálculo automático de horas extras
- Desconto automático de 1h de almoço
- Validações de horários e limites

### Consultas
- Visualizar todos os registros de ponto de um funcionário
- Histórico completo de marcações

---

## Tecnologias

- **Java 8+** - Linguagem de programação
- **Java Time API** - Manipulação de datas e horários
- **Collections Framework** - Estruturas de dados
- **Scanner** - Entrada de dados do usuário

---

## Estrutura do Projeto

```
src/
├── app.java                              
│   └── Main.java                          # Ponto de entrada da aplicação
├── model/                                 # Camada de Modelo (Entidades)
│   ├── Funcionario.java                   # Classe abstrata base
│   ├── Gerente.java                       # Não bate ponto
│   ├── Coordenador.java                   # Máx 5h extras
│   ├── Analista.java                      # Máx 3h extras
│   ├── Assistente.java                    # Máx 3h extras
│   ├── Estagiario.java                    # Não bate ponto
│   └── RegistroPonto.java                 # Registro de entrada/saída
│
├── enums/                                 # Enumerações
│   └── TipoFuncionario.java              # Tipos e regras dos funcionários
│
├── service/                               # Camada de Serviço (Lógica de Negócio)
│   ├── GerenciadorFuncionarios.java      # CRUD de funcionários
│   └── GerenciadorPonto.java             # Gerenciamento de registros
│
├── util/                                  # Utilitários
│   └── Validador.java                    # Validações de regras
│
└── view/                                  # Camada de Apresentação
    └── Menu.java                         # Interface com usuário
```

---

## Pré-requisitos

Antes de começar, você precisa ter instalado:

- [Java JDK 8+](https://www.oracle.com/java/technologies/downloads/)
- IDE Java (recomendado):
    - [IntelliJ IDEA](https://www.jetbrains.com/idea/)
    - [Eclipse](https://www.eclipse.org/)
    - [VS Code](https://code.visualstudio.com/) com extensão Java

---

## Como Executar

### Opção 1: Via IDE

1. **Clone ou baixe o projeto**
   ```bash
   git clone https://github.com/Viniciustck/project-hr-portal.git
   cd portal-rh
   ```

2. **Abra o projeto na sua IDE favorita**
    - IntelliJ IDEA: File > Open → selecione a pasta do projeto
    - Eclipse: File > Import > Existing Projects

3. **Execute a classe Main.java**
    - Clique com botão direito em Main.java
    - Selecione Run 'Main.main()'

### Opção 2: Via Terminal

1. **Navegue até a pasta src/**
   ```bash
   cd src
   ```

2. **Compile todos os arquivos**
   ```bash
   javac Main.java model/*.java enums/*.java service/*.java util/*.java view/*.java
   ```

3. **Execute o programa**
   ```bash
   java Main
   ```

---

## Regras de Negócio

### Tipos de Funcionários

| Tipo | Bate Ponto? | Limite Horas Extras |
|------|-------------|---------------------|
| **Gerente** | Não | - |
| **Coordenador** | Sim | 5 horas/dia |
| **Analista** | Sim | 3 horas/dia |
| **Assistente** | Sim | 3 horas/dia |
| **Estagiário** | Não | - |

### Validações de Horário

- Horário de entrada: a partir das 06:00
- Horário de saída: até às 22:00
- Saída deve ser posterior à entrada
- Desconto automático de 1 hora de almoço

### Cálculo de Horas

```
Horas Trabalhadas = (Horário Saída - Horário Entrada) - 1h almoço
Horas Extras = Horas Trabalhadas - 8h (se > 8h)
```

**Exemplo:**
- Entrada: 08:00
- Saída: 19:00
- Total: 11 horas
- Desconto almoço: 11h - 1h = 10h trabalhadas
- Horas extras: 10h - 8h = 2h extras

---

## Exemplos de Uso

### 1. Cadastrar Funcionário

```
═══════════════════════════════════════
          MENU PRINCIPAL
═══════════════════════════════════════
Escolha uma opção: 1

─── CADASTRAR FUNCIONÁRIO ───

=== TIPOS DE FUNCIONÁRIO ===
1. Gerente
2. Coordenador
3. Analista
4. Assistente
5. Estagiário

Escolha o tipo (1-5): 3
Nome do funcionário: João Silva

✓ Funcionário cadastrado com sucesso!
ID: F001 | Nome: João Silva | Tipo: Analista
```

### 2. Registrar Ponto

```
Escolha uma opção: 2

─── REGISTRAR PONTO ───
ID do funcionário: F001
Data (dd/MM/yyyy): 19/11/2025
Horário de entrada (HH:mm): 08:00
Horário de saída (HH:mm): 18:00

✓ Ponto registrado com sucesso!
Data: 19/11/2025 | Entrada: 08:00 | Saída: 18:00 | Trabalhadas: 9.0h | Extras: 1.0h
```

### 3. Tentativa de Registro Inválido

```
─── REGISTRAR PONTO ───
ID do funcionário: F002
[Gerente]

Erro: Funcionários do tipo Gerente não registram ponto!
```

### 4. Excesso de Horas Extras

```
─── REGISTRAR PONTO ───
ID do funcionário: F003
[Analista, entrada 08:00, saída 20:00]

Erro: Horas extras (4.0h) excedem o limite de 3h para Analista!
```

---

## Arquitetura

### Padrões de Design Utilizados

#### 1. MVC Simplificado
- **Model**: Classes de domínio (Funcionario, RegistroPonto)
- **View**: Interface com usuário (Menu)
- **Controller**: Lógica de negócio (Services)

#### 2. Factory Pattern
```java
// GerenciadorFuncionarios cria funcionários baseado no tipo
Funcionario f = criarFuncionario(TipoFuncionario.ANALISTA, "João");
```

#### 3. Repository Pattern
```java
// GerenciadorFuncionarios gerencia a "persistência" em memória
Map<String, Funcionario> funcionarios = new HashMap<>();
```

#### 4. Strategy Pattern (via Enum)
```java
// Cada tipo de funcionário tem suas próprias regras
enum TipoFuncionario {
    ANALISTA("Analista", true, 3),  // bate ponto, 3h extras
    GERENTE("Gerente", false, 0)    // não bate ponto
}
```

### Princípios SOLID Aplicados

- **S**ingle Responsibility: Cada classe tem uma responsabilidade única
- **O**pen/Closed: Fácil adicionar novos tipos de funcionários
- **L**iskov Substitution: Subclasses de Funcionario são intercambiáveis
- **I**nterface Segregation: Interfaces específicas (não aplicável neste projeto)
- **D**ependency Inversion: Services dependem de abstrações

---

## Testes Sugeridos

### Cenários de Teste

1. **Cadastro de Funcionários**
    - Cadastrar cada tipo de funcionário
    - Tentar cadastrar com nome inválido (< 3 caracteres)
    - Verificar geração automática de IDs sequenciais

2. **Registro de Ponto**
    - Registrar ponto válido para Analista
    - Registrar ponto válido para Coordenador
    - Tentar registrar ponto para Gerente (deve falhar)
    - Tentar registrar ponto para Estagiário (deve falhar)
    - Entrada antes das 06:00 (deve falhar)
    - Saída após 22:00 (deve falhar)
    - Saída antes da entrada (deve falhar)
    - Horas extras acima do limite (deve falhar)

3. **Consultas**
    - Listar funcionários vazios
    - Buscar funcionário inexistente
    - Ver registros de funcionário sem registros

---

## Diagrama de Classes (Simplificado)

```
┌─────────────────┐
│ TipoFuncionario │ (enum)
├─────────────────┤
│ GERENTE         │
│ COORDENADOR     │
│ ANALISTA        │
│ ASSISTENTE      │
│ ESTAGIARIO      │
└─────────────────┘
         ↑
         │ usa
         │
┌─────────────────┐        ┌──────────────────┐
│  <<abstract>>   │        │ RegistroPonto    │
│   Funcionario   │◆──────→│                  │
├─────────────────┤        ├──────────────────┤
│ - id: String    │        │ - data           │
│ - nome: String  │        │ - horaEntrada    │
│ - tipo: Enum    │        │ - horaSaida      │
│ - registros[]   │        │ - horasTrabalhadas│
└─────────────────┘        └──────────────────┘
         ↑
         │ herda
    ┌────┴────┬─────────┬──────────┬───────────┐
    │         │         │          │           │
┌────────┐ ┌──────────┐ ┌────────┐ ┌─────────┐ ┌──────────┐
│Gerente │ │Coordenador│ │Analista│ │Assistente│ │Estagiario│
└────────┘ └──────────┘ └────────┘ └─────────┘ └──────────┘
```

---

## Melhorias Futuras

- Persistência em banco de dados (JDBC)
- Exportação de relatórios (CSV/PDF)
- Interface gráfica (JavaFX/Swing)
- Autenticação de usuários
- Cálculo de salário baseado em horas
- Geração de folha de pagamento
- Notificações de ponto não batido
- Dashboard com gráficos
- API REST para integração

---

## Como Contribuir

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/NovaFuncionalidade`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/NovaFuncionalidade`)
5. Abra um Pull Request

---

## Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---


<div align="center">

**Desenvolvido com Java**

</div>