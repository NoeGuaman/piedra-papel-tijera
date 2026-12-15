# Piedra, Papel o Tijera

Proyecto del taller **Scrumban + DevOps con GitHub** (Somos F5).

## Cómo jugar
1. Ve a la pestaña **Releases** de este repositorio y descarga `juego.jar`.
2. En una terminal, dentro de la carpeta donde lo hayas descargado:
   ```
   java -jar juego.jar
   ```

## Cómo trabajamos en este repo
- Nadie sube cambios directamente a `main`.
- Cada tarea es una **Issue** del tablero.
- Cada Issue se hace en su propia rama: `feature/nombre-corto`.
- Los cambios entran con un **Pull Request** que revisa otra persona del equipo.
- Los tests se ejecutan solos en cada Pull Request (CI).
- Al fusionar en `main` se publica una nueva versión del juego (CD).
- Las claves y tokens van en **GitHub Secrets**, nunca en el código.
