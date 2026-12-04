Se você quiser deixar o seu README ainda mais técnico e completo — detalhando a arquitetura, o design das telas e as escolhas de implementação em Java —, aqui está uma versão estendida e aprimorada que você pode usar:

---

#  BudiQuiz

O **BudiQuiz** é uma aplicação desktop desenvolvida em **Java** utilizando a biblioteca **Java Swing**, estruturada no modelo de arquitetura orientada a componentes visuais da **NetBeans GUI Builder**. O sistema consiste em um jogo interativo de perguntas e respostas (Quiz) focado em testar e consolidar conhecimentos sobre a **História, Filosofia e Práticas do Budismo**.

---

##  Especificações Técnicas e Arquitetura

* **Linguagem:** Java (JDK 8 ou superior).
* **Interface Gráfica (GUI):** Java Swing (`JFrame`, `JPanel`, `JDesktopPane`).
* **Gerenciamento de Layouts:** Utilização combinada de gerenciadores nativos para alinhamento responsivo e centralizado, com destaque para o **`GridBagLayout`** nas telas de feedback e menus para posicionamento preciso de componentes customizados.
* **Persistência Visual de Componentes (`.form`):** Os layouts das telas são estruturados utilizando arquivos descritivos XML do NetBeans (`.form`), garantindo a separação entre a lógica de negócio estrutural nas classes `.java` e a renderização gráfica dos elementos.
* **Controle de Versão:** Gerenciado localmente e integrado ao **Git / GitHub**, com histórico de commits estruturados e resolução de conflitos de merge em arquivos de metadados visuais.

---

##  Estrutura de Telas e Componentes

A aplicação é modularizada em diferentes painéis e janelas, permitindo uma transição fluida de estados durante a execução do jogo:

1. **`TelaMenu` (JFrame Principal):**
* Implementa um `JDesktopPane` centralizado.
* Utiliza botões estilizados personalizados com bordas transparentes e remoção de preenchimento (`contentAreaFilled = false`) para harmonia visual com o design minimalista.


2. **`telaIntroducao` (Painel de Regras):**
* Exibe a proposta e o escopo das 10 questões do quiz, utilizando formatação HTML integrada em componentes `JLabel` para quebras de linha automáticas e estilizadas.


3. **`Quizzes` (Core do Jogo):**
* Motor dinâmico de exibição de perguntas de múltipla escolha.
* Validação de respostas em tempo de execução e contagem de acertos/erros.


4. **`telaVitoria` & `telaFalhou` (Telas de Feedback):**
* Telas responsivas estruturadas via `GridBagLayout` para exibição de ícones condicionais (`win.png` / `YouFail.png`) e botões de reinicialização de estado (`again.png` / `recomeçar.png`).



---

##  Como Executar o Projeto Localmente

### Pré-requisitos

* **Java Development Kit (JDK 8+)** instalado.
* **NetBeans IDE** (ou outra IDE Java compatível com suporte a projetos ant/maven baseados em Java Swing).

### Passo a Passo:

1. Clone o repositório em sua máquina:
```bash
git clone https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git

```
Ou copie o caminho no explorador de arquivos:
```bash
QuizBudismo-main/

```

2. Abra o **NetBeans**.
3. Vá em **File > Open Project** e selecione a pasta raiz do **BudiQuiz**.
4. Clique com o botão direito no projeto e selecione **Clean and Build** (Isso garante a compilação correta dos arquivos de código-fonte e o mapeamento dos recursos estáticos em `/imagens/`).
5. Pressione **F6** para executar a aplicação a partir da classe principal (`TelaMenu`).

---

##  Organização dos Pacotes

* `src/view/` — Contém as classes controladoras das telas em Java (`.java`) e os metadados de layout gráfico (`.form`).
* `src/imagens/` — Repositório de recursos gráficos estáticos (.png) utilizados para customização de ícones, botões e planos de fundo.


