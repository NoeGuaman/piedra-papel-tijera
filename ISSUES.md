# Issues del Sprint 1 (para copiar y pegar en GitHub)

---
## 1. Mostrar el marcador al final de cada ronda  ⭐
**Como** jugador **quiero** ver cuántas rondas llevo ganadas yo y cuántas la máquina **para** saber cómo va la partida.

**Criterios de aceptación**
- [ ] Después de cada ronda se muestra: `Marcador -> Tú: X | Máquina: Y`
- [ ] Los empates no suman puntos

---
## 2. Mensaje "¡Empate!" con su test  ⭐⭐
**Como** jugador **quiero** un mensaje claro cuando empatamos.

**Criterios de aceptación**
- [ ] Si hay empate se muestra `¡Empate! Los dos habéis elegido <jugada>`
- [ ] Hay un test nuevo en `JuegoTest` que comprueba los tres empates posibles

---
## 3. Validar entradas incorrectas  ⭐⭐
**Como** jugador **quiero** que el juego me avise si escribo mal la jugada (por ejemplo "pidra").

**Criterios de aceptación**
- [ ] Si la jugada no es válida se muestra `Jugada no válida, prueba otra vez` y no se juega la ronda
- [ ] Se aceptan mayúsculas y espacios ("  PIEDRA ")
- [ ] Hay un método `Juego.esValida(String jugada)` con su test

---
## 4. Modo "al mejor de 3"  ⭐⭐
**Como** jugador **quiero** que la partida termine cuando alguien gane 2 rondas.

**Criterios de aceptación**
- [ ] La partida acaba sola cuando alguien llega a 2 victorias
- [ ] Se muestra quién ha ganado la partida

---
## 5. Ampliar a Lagarto y Spock  ⭐⭐⭐
**Como** fan de The Big Bang Theory **quiero** jugar a la versión ampliada.

Reglas: tijera corta papel, papel tapa piedra, piedra aplasta lagarto, lagarto envenena a Spock, Spock rompe tijera, tijera decapita lagarto, lagarto devora papel, papel desautoriza a Spock, Spock vaporiza piedra, piedra aplasta tijera.

**Criterios de aceptación**
- [ ] `Juego.ganador` funciona con las 5 jugadas
- [ ] Hay al menos 5 tests nuevos
- [ ] Los tests antiguos siguen pasando

---
## 🚨 Incidente (solo docente): el marcador suma mal
**Bug en producción:** cuando hay empate, el marcador suma un punto a la máquina.

**Criterios de aceptación**
- [ ] Se arregla en una rama `hotfix/marcador-empate`
- [ ] Hay un test que reproduce el fallo y ahora pasa
- [ ] El arreglo llega a producción (nueva Release)
