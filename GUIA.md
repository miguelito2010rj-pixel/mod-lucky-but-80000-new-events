# Guia de compilação — Lucky One Block 26.3

## Opção A: compilar pelo GitHub

1. Crie um repositório no GitHub.
2. Envie **todo o conteúdo** desta pasta, incluindo a pasta oculta `.github/workflows/`.
3. Abra a aba **Actions**.
4. Execute o workflow **Build Lucky One Block** (ou faça um `push` para dispará-lo).
5. Quando terminar, baixe o artefato `luckyoneblock-26.3`.
6. Dentro do ZIP do artefato estará o JAR para a pasta `mods` do servidor.

## Opção B: compilar no computador

1. Instale o JDK 25.
2. Instale Gradle 9.6.0.
3. Abra o terminal na pasta do projeto.
4. Execute `gradle build`.
5. Pegue o JAR de distribuição em `build/libs/` (não use o arquivo `-sources.jar`).

## Instalação no servidor

1. Use um servidor Fabric para Minecraft Java 26.3.
2. Coloque Fabric API e o JAR Lucky One Block na pasta `mods` do **servidor**.
3. Inicie o servidor.
4. Entre como operador, posicione-se sobre o local escolhido e execute `/onelucky set`.
5. Jogadores podem entrar com cliente vanilla; não instalam este mod.

## Comandos

- `/onelucky set` — define o bloco abaixo dos pés do operador e salva a dimensão.
- `/onelucky count` — mostra a quantidade de eventos carregados.
- `/onelucky test <n>` — executa o evento de número `n` para teste.

## Notas

- Requer Java 25.
- Versões de build configuradas conforme a página oficial do Fabric para Minecraft 26.3.
- Se um evento falhar durante o jogo, consulte `logs/latest.log`; o mod registra o nome do evento e o comando que falhou.
- A compilação e o teste em jogo ainda precisam ser executados num ambiente com JDK 25 e Minecraft/Fabric 26.3.


## Expansão de itens e portais dimensionais

A expansão adiciona 20.000 eventos de recompensa usando IDs do registro de itens do Minecraft instalado no servidor. Cada item registrado (exceto `air`) recebe variações de quantidade; os eventos são gerados quando o servidor inicia.

Também acompanha um datapack em `datapack/LuckyOneBlockDimensions`. **Copie a pasta `LuckyOneBlockDimensions` para a pasta `datapacks` do mundo** (por exemplo, `world/datapacks/LuckyOneBlockDimensions`) e reinicie o servidor. Ele cria dez dimensões especiais: multiverso infinito, céu, Nether alternativo, End alternativo, gelo, deserto, Deep Dark, cogumelos, ametista e slime.

Os eventos de portal constroem um arco visual no local do Lucky Block e transportam o jogador para uma posição aleatória na dimensão escolhida. O multiverso infinito usa geração de terreno do Overworld e espalha o jogador por uma área de até 10 milhões de blocos; isso oferece bilhões de coordenadas possíveis, **não bilhões de IDs de dimensão separados**. O Minecraft carrega definições de dimensões por datapack, portanto não é viável registrar dois bilhões de dimensões independentes.

Os nomes dos eventos não são enviados ao chat. As mensagens normais do Minecraft e as respostas administrativas de `/onelucky set` e `/onelucky count` continuam funcionando.
