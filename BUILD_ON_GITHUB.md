# Compilar Advanced PowerGems no GitHub Actions

## Versões fixadas
- Minecraft: 1.21.1
- NeoForge: 21.1.268
- Java: 21 (Temurin)
- Gradle: 8.10.2
- Advanced Netherite: 2.3.1 (dependência obrigatória no jogo)
- Power Gems: 1.0 (dependência obrigatória no jogo)

## IMPORTANTE: estrutura do repositório
Este ZIP já está organizado para que o conteúdo de `AdvancedPowerGems/` seja a raiz do repositório GitHub.

Ao enviar os arquivos, envie **o conteúdo desta pasta**, incluindo a pasta oculta `.github`, diretamente para a raiz do repositório. O caminho precisa ficar exatamente assim:

```
.github/workflows/build.yml
build.gradle
settings.gradle
gradle.properties
src/main/java/...
src/main/resources/...
```

Não deixe assim:

```
AdvancedPowerGems/.github/workflows/build.yml
```

O erro 404 anterior aconteceu porque o GitHub Actions não encontrou o workflow quando `.github/workflows` ficou dentro de uma pasta adicional, em vez de ficar na raiz do repositório.

## Executar
1. Crie/abra o repositório GitHub.
2. Extraia este ZIP no computador.
3. Entre na pasta `AdvancedPowerGems` extraída.
4. Envie **todos os itens que estão dentro dela**, inclusive `.github`, para a raiz do repositório.
5. Faça commit.
6. Abra a aba **Actions**. O workflow `Build Advanced PowerGems` deve aparecer.
7. Se não iniciar automaticamente, abra o workflow e clique em **Run workflow**.
8. Quando terminar com sucesso, abra a execução e baixe o artefato `AdvancedPowerGems-1.0.1`.
9. Dentro do artefato estará o JAR em `build/libs/`.

Não renomeie a pasta `.github` e não crie `workflows` como uma pasta irmã de `.github`.
