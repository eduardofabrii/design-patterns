# Atividade

Suponha que você precise redesenhar a tabela (ou talvez outros componentes relacionados) sempre que
os dados da tabela mudarem.
---

## 🎯 Objetivo da Atividade

Implemente uma solução que permita a esses componentes saberem que a mudança ocorreu.

---

## ✅ Solução: padrão Observer

O `TableData` passou a ser o **subject**: ele não conhece quem o desenha, apenas avisa a todos os
interessados que algo mudou.

| Papel no padrão | Classe |
|---|---|
| Observer | `table.event.TableDataListener` |
| Evento | `table.event.TableDataEvent` + `table.event.TableChangeType` |
| Subject (contrato) | `table.model.TableData` (`addListener` / `removeListener`) |
| Subject (base) | `table.model.AbstractTableData` (lista de observadores + `fireDataChanged`) |
| Subject (concreto) | `table.model.ColumnTableData` (`add`, `set`, `remove`, `clear`, `addColumn`) |
| Observadores | `table.Table` e `table.StatusBar` |

Como funciona:

1. `ColumnTableData` agora é mutável. Cada alteração dispara um `TableDataEvent` descrevendo o que
   mudou (`ROW_ADDED`, `ROW_REMOVED`, `ROW_UPDATED` ou `STRUCTURE_CHANGED`).
2. `Table` implementa `TableDataListener` e se registra nos dados no construtor. Ao ser notificada,
   ela descarta o desenho em cache (`invalidate`) e, se `autoRedraw` estiver ligado, se reimprime
   sozinha. O `toString()` só refaz o desenho quando ele está sujo.
3. `StatusBar` é um segundo componente que observa a **mesma** fonte de dados e mostra a quantidade
   de registros e a última alteração — prova de que o padrão desacopla o modelo da visualização.
4. Como `TableDataListener` é uma interface funcional, dá para registrar um observador com lambda
   (veja o *log* de eventos na `Main`).

Quem altera os dados não chama ninguém: `dados.add(planeta)` é suficiente para a tabela, a barra de
status e o log se atualizarem. Componentes que saem de tela chamam `dispose()` para deixar de
observar.

O builder ganhou o atalho `new TableBuilder().dark().autoRedraw().withData(dados)`.

---

## 🛠️ Requisitos para Execução

* **Linguagem:** Java 17 ou superior

```bash
./gradlew run
```
