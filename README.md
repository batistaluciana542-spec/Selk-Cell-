# Selk Cell / Teclado de Símbolos

Este repositório foi reorganizado para hospedar o projeto Android **Meu Teclado de Símbolos**.

## Como obter o APK

1. Abra a aba **Actions** deste repositório.
2. Entre na execução mais recente do fluxo **Compilar APK do teclado**.
3. Na seção **Artifacts**, baixe `meu-teclado-de-simbolos-debug-apk`.
4. Extraia o ZIP baixado e instale `app-debug.apk` no Android.

O fluxo também pode ser iniciado manualmente em **Actions → Compilar APK do teclado → Run workflow**.

## Limitação do caractere

O teclado insere o caractere de uso privado Unicode `U+E000`. A fonte incluída desenha o símbolo na própria tecla, mas outros aplicativos precisam ter a mesma fonte para mostrar o desenho depois que o caractere é inserido. Sem suporte à fonte, o texto pode aparecer como um quadrado vazio. O teclado não instala fontes dentro de WhatsApp ou outros aplicativos.

O teclado não solicita permissão de internet e não transmite o conteúdo digitado.
