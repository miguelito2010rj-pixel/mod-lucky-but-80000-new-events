# Lucky One Block — Minecraft Java 26.3

Mod Fabric **somente para o servidor**. Os jogadores podem entrar usando o cliente vanilla, sem instalar este mod.

## O que foi ajustado nesta revisão

- Estrutura Gradle corrigida: classes Java em `src/main/java` e `fabric.mod.json` em `src/main/resources`.
- Workflow do GitHub Actions movido para `.github/workflows/build.yml`, local que o GitHub reconhece.
- Dependências atualizadas para as versões recomendadas pelo Fabric para 26.3.
- Dependências Fabric declaradas com `modImplementation`.
- Configuração agora grava também a dimensão do Lucky Block; assim, o bloco não é procurado sempre no Overworld.
- Execução dos comandos agora usa o jogador como entidade de origem (`@s`), em vez de montar um `execute as` com UUID.
- Criação da pasta de configuração antes de salvar o JSON.
- O mod declara `environment: "server"` e não inclui código de cliente.

## Como usar

1. Instale Fabric Loader e Fabric API 26.3 no servidor.
2. Coloque o JAR do mod na pasta `mods` do servidor.
3. Inicie o servidor e entre como operador.
4. Fique sobre o local desejado e execute `/onelucky set`.
5. Use `/onelucky count` para ver quantos eventos foram carregados.
6. Use `/onelucky test <n>` para testar um evento específico.

Os jogadores não precisam instalar o mod no cliente.

## Compilar

Requer JDK 25 e Gradle 9.6.0. Na pasta do projeto, execute:

```bash
gradle build
```

O JAR de distribuição será gerado em `build/libs/`.

Também há um workflow pronto: envie o conteúdo deste projeto para um repositório GitHub. Em **Actions**, execute **Build Lucky One Block** e baixe o artefato `luckyoneblock-26.3`.

## Configuração

O arquivo `config/luckyoneblock.json` é criado automaticamente depois de `/onelucky set`. Ele guarda as coordenadas, a dimensão e o ID do bloco visual. Projetos antigos sem a propriedade `dimension` continuam sendo carregados no Overworld.

## Observação importante

Esta revisão corrige problemas estruturais e de lógica identificados no código. Não foi possível executar a compilação nem testar dentro do Minecraft neste ambiente, então o JAR ainda precisa ser compilado e testado com JDK 25 e as dependências 26.3. Alguns eventos individuais usam formatos de dados/comandos que podem ter mudado no Minecraft recente; se algum falhar, o servidor registra o evento e o comando no `latest.log`.


## Expansão de itens e portais dimensionais

A expansão adiciona 20.000 eventos de recompensa usando IDs do registro de itens do Minecraft instalado no servidor. Cada item registrado (exceto `air`) recebe variações de quantidade; os eventos são gerados quando o servidor inicia.

Também acompanha um datapack em `datapack/LuckyOneBlockDimensions`. **Copie a pasta `LuckyOneBlockDimensions` para a pasta `datapacks` do mundo** (por exemplo, `world/datapacks/LuckyOneBlockDimensions`) e reinicie o servidor. Ele cria dez dimensões especiais: multiverso infinito, céu, Nether alternativo, End alternativo, gelo, deserto, Deep Dark, cogumelos, ametista e slime.

Os eventos de portal constroem um arco visual no local do Lucky Block e transportam o jogador para uma posição aleatória na dimensão escolhida. O multiverso infinito usa geração de terreno do Overworld e espalha o jogador por uma área de até 10 milhões de blocos; isso oferece bilhões de coordenadas possíveis, **não bilhões de IDs de dimensão separados**. O Minecraft carrega definições de dimensões por datapack, portanto não é viável registrar dois bilhões de dimensões independentes.

Os nomes dos eventos não são enviados ao chat. As mensagens normais do Minecraft e as respostas administrativas de `/onelucky set` e `/onelucky count` continuam funcionando.
