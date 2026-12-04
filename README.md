# Arctic Client — Minecraft Java 1.21.11

Client Fabric-only para Minecraft Java 1.21.11, Java 21 e Yarn mappings.

## Estado atual

Esta é a fundação inicial do projeto:
- Inicializador client-only.
- Gerenciador de módulos e categorias.
- Event Bus genérico.
- Build automatizado pelo GitHub Actions.

Ainda não há módulos de gameplay, ClickGUI, HUD ou persistência de configurações nesta etapa.

## Toolchain

- Minecraft: 1.21.11
- Java: 21
- Yarn: 1.21.11+build.6
- Fabric Loader: 0.19.3
- Fabric API: 0.141.4+1.21.11
- Fabric Loom Remap: 1.17.13
- Gradle: 9.6.1

## Build e downloads

O workflow **Build Arctic Client** executa em cada push na branch `main` e também pode ser iniciado manualmente na aba **Actions**.

Quando a compilação termina com sucesso, a execução publica dois artefatos:
- `Arctic-Client-1.21.11`: JAR remapeado para instalar como mod Fabric.
- `Arctic-Client-1.21.11-source`: ZIP do código-fonte.

Os artefatos ficam disponíveis na página da execução por 30 dias. O JAR só deve ser instalado se a execução estiver marcada como **Success**.

## Instalação no launcher

Baixe o artefato JAR e importe-o no perfil Fabric do Minecraft 1.21.11. Este projeto é client-only.
