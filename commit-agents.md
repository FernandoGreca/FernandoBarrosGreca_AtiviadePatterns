# Guia de Commits

Este documento define o padrão obrigatório de commits do projeto.

O objetivo é garantir **consistência, rastreabilidade e clareza** no histórico do projeto.

---

## 🎯 Objetivo Principal

* Cada commit deve representar **uma única alteração lógica**.
* Preferencialmente realizar commits por arquivo.
* Quando múltiplos arquivos fizerem parte da mesma implementação, correção ou refatoração, eles podem ser agrupados no mesmo commit.
* O agrupamento deve ocorrer apenas quando os arquivos estiverem diretamente relacionados ao mesmo contexto de alteração.
* A mensagem deve descrever claramente a alteração realizada como um todo.

---

## 📌 Regra Obrigatória de Estrutura

```bash
:emoji: - descrição clara e objetiva da alteração realizada
```

---

## 📋 Regras Gerais

### 1️⃣ Unidade Lógica por Commit (Obrigatório)

* Cada commit deve representar apenas uma responsabilidade.
* Preferir commits por arquivo quando a alteração for isolada.
* É permitido agrupar vários arquivos quando todos participarem da mesma entrega.
* Nunca misturar funcionalidades, correções ou refatorações distintas no mesmo commit.
* A descrição deve refletir exatamente a alteração implementada.

### Exemplos de agrupamento permitido

✅ Controller, Service e DTO da mesma funcionalidade.

✅ Arquivos relacionados à mesma correção de bug.

✅ Refatoração que impacta múltiplos arquivos do mesmo fluxo.

### Exemplos de agrupamento incorreto

🚫 Correção de autenticação junto com ajustes em relatórios.

🚫 Nova funcionalidade junto com refatoração não relacionada.

🚫 Alterações de contextos diferentes no mesmo commit.

---

### 2️⃣ Idioma

* Sempre escrever em **Português do Brasil**.
* Texto objetivo e técnico.
* Não usar descrições genéricas como:

  * `ajustes`
  * `melhorias`
  * `alterações diversas`

---

### 3️⃣ Uso de Emoji (Padrão Gitmoji)

* Utilizar exclusivamente emojis do padrão oficial:
  👉 https://gitmoji.dev/

* O emoji deve representar corretamente o tipo da alteração.

| Tipo de Alteração   | Emoji |
| ------------------- | ----- |
| Nova funcionalidade | ✨     |
| Correção de bug     | 🐛    |
| Refatoração         | ♻️    |
| Documentação        | 📚    |
| Configuração        | 🔧    |
| Correção crítica    | 🚑    |
| Estilização         | 🎨    |
| Performance         | 🚀    |
| Testes              | 🧪    |
| UI                  | 💄    |

---

## 🧠 Como o Codex Deve Gerar o Commit

Ao analisar as alterações:

1. Identificar a alteração lógica principal.
2. Determinar se os arquivos pertencem ao mesmo contexto.
3. Agrupar arquivos relacionados quando fizer sentido.
4. Escolher o Gitmoji adequado.
5. Criar uma descrição curta, específica e facilmente compreensível.
6. Evitar descrições genéricas ou excessivamente detalhadas.

---

## ✅ Exemplos Corretos

```bash
✨ - adiciona fluxo de criação de usuário
```

```bash
🐛 - corrige validação de CPF no cadastro de clientes
```

```bash
♻️ - refatora autenticação para remover duplicação de regras
```

```bash
🚀 - otimiza consulta de pedidos utilizando índices do MongoDB
```

```bash
📚 - documenta fluxo de autenticação da API
```

---

## ❌ Exemplos Incorretos

🚫 Muito genérico:

```bash
✨ - melhorias na api
```

🚫 Múltiplas responsabilidades:

```bash
♻️ - refatora autenticação e adiciona endpoint de relatórios
```

🚫 Sem emoji:

```bash
adiciona endpoint de login
```

---

## 📌 Regra Final e Obrigatória

Sempre:

* Manter uma única alteração lógica por commit.
* Preferir granularidade, mas agrupar arquivos relacionados quando fizer sentido.
* Utilizar Gitmoji.
* Escrever descrições claras, específicas e objetivas.
* Evitar commits genéricos.
* Não misturar contextos diferentes no mesmo commit.
