# Help Desk

Sistema de chamados de TI em Java, com prazo de atendimento (SLA) contado em **horas úteis**.

> Projeto pessoal em desenvolvimento. Por enquanto, contém só as regras de negócio e os testes: ainda não tem tela, API nem banco de dados.

## O problema

Um chamado com prazo de 8 horas, aberto na sexta às 16h, não deveria vencer à meia-noite, com o expediente já encerrado.

Contando só o horário de atendimento, ele vence na **segunda às 16h**:

| Dia | Horário contado | Horas úteis |
|---|---|---|
| Sexta | 16h às 17h | 1 |
| Sábado e domingo | sem expediente | 0 |
| Segunda | 9h às 16h | 7 |
| **Total** | | **8** |

## O que já funciona

- Abrir, assumir, pausar, retomar, concluir e cancelar chamados
- Regras de permissão: só técnico assume, só o responsável conclui e só o solicitante cancela, informando o motivo
- Bloqueio de usuário inativo ao abrir ou assumir um chamado
- Listagem por perfil: o solicitante vê os próprios chamados, e o técnico vê todos
- Filtro por status
- Cálculo do vencimento em horas úteis
- Identificação de chamados atrasados

## Prazos por prioridade

| Prioridade | Prazo |
|---|---|
| Alta | 8 horas úteis |
| Média | 24 horas úteis |
| Baixa | 40 horas úteis |

O expediente considerado é de segunda a sexta, das 9h às 17h.

## Como o prazo é calculado

O método `calcularPrazo`, da classe [`Expediente`](src/main/java/helpdesk/Expediente.java), avança no calendário de minuto em minuto e só desconta do prazo quando o expediente está aberto.

Não é o jeito mais rápido de calcular, mas é curto e fácil de ler e de testar.

## Como rodar os testes

Você precisa do **Java 25** e do **Maven**.

```bash
git clone https://github.com/NatanLima3103/helpdesk.git
cd helpdesk
mvn test
```

Os testes usam JUnit e cobrem o expediente, os prazos por prioridade, o vencimento e o atraso dos chamados.

## Estrutura

| Classe | Responsabilidade |
|---|---|
| `Demanda` | O chamado, seus status e as regras de cada ação |
| `Expediente` | Dias úteis, horário de atendimento e cálculo do prazo |
| `CentralDemandas` | Registro, listagem e filtro dos chamados |
| `Usuario` | Dados, perfil e situação do usuário |
| `Prioridade`, `Status`, `Perfil` | Valores fixos usados nas regras |

## O que ainda falta

- [ ] Considerar feriados no cálculo do prazo
- [ ] Pausar o prazo enquanto o chamado aguarda o usuário

## Autor

Natan Lima · [GitHub](https://github.com/NatanLima3103)