# Controlador de Tarefas

## Descrição do Projeto

Sistema de gerenciamento de atividades para equipes, permitindo o cadastro de tarefas, definição de responsáveis e acompanhamento da porcentagem de conclusão. Desenvolvido em Kotlin para Android, utilizando arquitetura MVVM com SQLite para persistência local.

## Funcionalidades

- **Cadastro de Tarefas**: Formulário intuitivo com campos para descrição, responsável e porcentagem de conclusão
- **Acompanhamento Visual**: Lista de tarefas com barras de progresso para visualização rápida do status
- **Edição em Tempo Real**: Dialog para modificar tarefas existentes diretamente da lista
- **Controle de Progresso**: SeekBar interativa para definir porcentagem de conclusão (0-100%)
- **Persistência de Dados**: Armazenamento local utilizando SQLite com operações CRUD completas

## Tecnologias Utilizadas

- **Linguagem**: Kotlin
- **Arquitetura**: MVVM com Fragmentos
- **Banco de Dados**: SQLite com SQLiteOpenHelper
- **UI**: ViewPager2, TabLayout, RecyclerView, SeekBar, ProgressBar
- **Navegação**: Abas deslizantes entre cadastro e lista

## Estrutura do Projeto

### Classes Principais

- **Tarefa**: Data class representando a entidade tarefa
- **TarefaHelper**: Gerenciador do banco de dados SQLite
- **CadastroFragment**: Tela de cadastro de novas tarefas
- **ListaFragment**: Tela de listagem e acompanhamento
- **TarefaAdapter**: Adaptador para o RecyclerView
- **EditarDialog**: Dialog para edição de tarefas
- **ViewPagerAdapter**: Adaptador para navegação por abas
- **MainActivity**: Activity principal contendo a estrutura de abas

### Layouts

- **activity_main.xml**: Layout principal com TabLayout e ViewPager2
- **fragment_cadastro.xml**: Formulário de cadastro com SeekBar
- **fragment_lista.xml**: Container da lista de tarefas
- **item_tarefa.xml**: Item individual da lista com ProgressBar
- **dialog_editar.xml**: Formulário de edição em dialog

## Estrutura do Banco de Dados

### Tabela: tarefas

| Campo | Tipo | Descrição |
|-------|------|-----------|
| id | INTEGER | Chave primária autoincrement |
| descricao | TEXT | Descrição da tarefa |
| responsavel | TEXT | Nome do responsável |
| porcentagem | INTEGER | Porcentagem de conclusão (0-100) |

## Instalação e Execução

1. Clone o repositório
2. Abra o projeto no Android Studio
3. Sincronize as dependências do Gradle
4. Execute em um emulador ou dispositivo físico

## Como Usar

1. **Cadastrar Tarefa**:
   - Acesse a aba "Nova Tarefa"
   - Preencha descrição e responsável
   - Ajuste a porcentagem com a SeekBar
   - Clique em "Salvar Tarefa"

2. **Visualizar Tarefas**:
   - Acesse a aba "Acompanhamento"
   - Veja a lista com barras de progresso
   - Clique em qualquer tarefa para editar

3. **Editar/Excluir**:
   - Clique em uma tarefa na lista
   - No dialog, modifique os dados
   - Use "Salvar" para atualizar ou "Excluir" para remover

## Funcionalidades Técnicas

- **Validação de Campos**: Verificação de campos obrigatórios
- **Atualização Automática**: Lista se atualiza após edições
- **Feedback Visual**: Toast messages para confirmações
- **Navegação Intuitiva**: Abas deslizantes entre telas
- **Persistência Robusta**: Operações seguras no banco de dados

## Desenvolvimento

Projeto desenvolvido como parte da disciplina de Programação para Dispositivos Móveis, seguindo boas práticas de desenvolvimento Android e padrões de arquitetura recomendados.

## Autor

Desenvolvido como projeto acadêmico para controle e gerenciamento de tarefas em equipe por Alan Ferreira de Souza na disciplina de Programação de Dispositivos Móveis
