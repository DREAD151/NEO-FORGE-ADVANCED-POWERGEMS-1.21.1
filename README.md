# Advanced PowerGems

Addon para Minecraft 1.21.1 / NeoForge 21.1.268 / Java 21.

Dependências: Advanced Netherite 2.3.1 e Power Gems 1.0.

## O que está incluído
- Oito conjuntos de armadura e oito espadas temáticas, além das ferramentas e lingotes aprimorados.
- Bônus de armadura por quantidade de peças equipadas; veja `CHANGE_REPORT_PT_BR.txt` para a tabela de efeitos e níveis.
- Oito receitas de lingotes aprimorados e receitas de ferraria para evoluir armaduras e equipamentos a partir do tier Netherite + Diamond.
- A bancada usa o molde de melhoria de Netherite vanilla, como nas receitas do Advanced Netherite.
- Não há item Super Power Gem / `*_amplified_gem` na progressão.

## Compilar
Abra o repositório no GitHub e execute o workflow **Build Advanced PowerGems** em Actions, ou envie um commit para `main`/`master`. O workflow usa Java 21 e Gradle 8.14. O JAR será publicado como artefato da execução.

A compilação e os testes dentro do Minecraft ainda precisam ser executados. Consulte `CHANGE_REPORT_PT_BR.txt` para pendências.


Versão 1.0.3: confirmação e padronização documentada do uso obrigatório do Molde de Melhoria de Netherita (molde de ferraria) em todas as receitas de evolução para equipamentos PowerGem. As receitas continuam aceitando os estágios suportados do Advanced Netherite. Consulte CHANGE_REPORT_PT_BR.txt.


## Version 1.0.9 — Tourmaline behavior

Amplified Tourmaline retains Regeneration and Hero of the Village: one piece grants level II, two level III, three level IV, and four level V. The resurrection ability remains removed. The addon only applies these effects while matching Advanced PowerGems amplified Tourmaline armor is equipped; normal Power Gems Tourmaline armor is not counted by this handler.
