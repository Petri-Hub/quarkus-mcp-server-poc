<h1 align="center">🔌 quarkus-mcp-server-poc</h1>

<br>

<h3 align="center">A Model Context Protocol server in Java, on Quarkus.<br>Built as the demo for an internal talk on how MCP works</h3>

<p align="center">
  <img alt="Top language" src="https://img.shields.io/github/languages/top/Petri-Hub/quarkus-mcp-server-poc" /> <a href="https://github.com/Petri-Hub/quarkus-mcp-server-poc/commits/main"><img alt="Last commit" src="https://img.shields.io/github/last-commit/Petri-Hub/quarkus-mcp-server-poc" /></a>
</p>

<br>

## About

> **TL;DR:** the live demo for a talk I gave on how MCP works under the hood. The domain is a todo list on purpose, small enough to ignore, so what's left to look at is the protocol itself: tools, resources, templates, completion and elicitation.

## The talk

I presented it at Café com Conhecimento, the internal sessions where people at Globals share something they've been studying. Most material on MCP stops at "the model calls a tool"; this talk went a level below, into the handshake between client and server, the JSON-RPC messages they exchange and the transport that carries them.

This server was the live part. An MCP client made for testing servers connected to it during the talk, so each primitive could be watched as it happened instead of only described. It's also Java, while most MCP servers out there are TypeScript or Python.

## What it demonstrates

| Primitive | Where | What it does |
|---|---|---|
| **Tools** | `TodoMcpTools` | `create-todo`, `update-todo` and `delete-todo`, callable by the model |
| **Resources** | `TodosMcpResources` | `poc:///todos`, the full list for the model to read |
| **Resource templates** | `TodosMcpResources` | `poc:///todos/{id}`, a single todo by id |
| **Completion** | `autocompleteGetTodoById` | Suggests existing ids while the template argument is filled in |
| **Elicitation** | `deleteTodo` | Asks the user to confirm before deleting, when the client supports it |
| **Structured content** | `ToolResponse.structuredSuccess` | Returns typed objects instead of text |
| **Validation** | Bean Validation on the DTOs | Rejects bad arguments before they reach the service |
| **Business errors** | `@WrapBusinessError` | Turns a missing todo into a protocol error instead of a stack trace |

## The same domain, two interfaces

`TodoService` is exposed twice: as REST for people and other services, and as MCP for models. Neither interface knows about the other, and the service knows about neither.

```
TodoController      (REST)  ─┐
                             ├─→ TodoService ─→ TodoRepository ─→ PostgreSQL
TodoMcpTools        (MCP)   ─┤
TodosMcpResources   (MCP)   ─┘
```

## What's inside

```sh
└── src/main
    ├── docker            # JVM and native container images
    └── java
        ├── constants     # tool and resource names, the contract the model calls by
        ├── controllers   # the REST interface
        ├── dtos          # create and update payloads, with validation
        ├── entities      # the Todo entity
        ├── exceptions    # domain errors
        ├── mcp           # the MCP interface: tools, resources and completion
        ├── repositories  # Panache repository
        └── services      # the logic both interfaces share
```

## Technologies

<table align="center">
  <tr>
    <td align="center" width="96"><img src="https://cdn.simpleicons.org/openjdk/9198A1" width="48" height="48" alt="Java" /><br>Java</td>
    <td align="center" width="96"><img src="https://cdn.simpleicons.org/quarkus" width="48" height="48" alt="Quarkus" /><br>Quarkus</td>
    <td align="center" width="96"><img src="https://cdn.simpleicons.org/modelcontextprotocol/9198A1" width="48" height="48" alt="MCP" /><br>MCP</td>
    <td align="center" width="96"><img src="https://cdn.simpleicons.org/hibernate" width="48" height="48" alt="Hibernate" /><br>Hibernate</td>
    <td align="center" width="96"><img src="https://cdn.simpleicons.org/postgresql" width="48" height="48" alt="PostgreSQL" /><br>PostgreSQL</td>
    <td align="center" width="96"><img src="https://cdn.simpleicons.org/apachemaven" width="48" height="48" alt="Maven" /><br>Maven</td>
    <td align="center" width="96"><img src="https://cdn.simpleicons.org/docker" width="48" height="48" alt="Docker" /><br>Docker</td>
  </tr>
</table>

## Running

Dev mode starts a PostgreSQL container on its own, so Docker is the only requirement besides Java 21:

```sh
./mvnw quarkus:dev
```

The REST and MCP endpoints come up together, and any MCP client pointed at the server discovers the tools and resources straight away.
