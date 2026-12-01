package br.luckyoneblock;

import java.util.List;

/** Um evento = nome + lista de comandos vanilla executados a partir da posicao do bloco, como o jogador. */
public record LuckyEvent(String name, List<String> commands) { }
