### Tanda de penals (`Jugador` i `Porter`)

* **La idea:** Simulem una tanda de 5 penals on l'usuari decideix cap a on xuta el jugador des del `Main`, mentre que el porter tria el seu costat de manera aleatòria abans de cada llançament.
* **Com han de ser els objectes:**
  * **Les direccions:** Farem servir un `enum` per representar els tres únics costats possibles del xut o de la parada (`ESQUERRA`, `CENTRE` o `DRETA`).
  * El **jugador** té un nom, una potència mínima de xut (validada entre 1 i 80) i una direcció de xut (utilitzant l'`enum`). Es pot crear (només nom, amb una potència mínima inicial per exemple de 10, i direcció esquerra) o complet passant-li tots els parametres.
  * Té un mètode per entrenar (sense paràmetres) que sempre augmenta la seva potència mínima en 10 punts, sense poder superar mai el topall de 80. També té un mètode per xutar, que retorna una força aleatòria entre el seu mínim actual i 100.
  * El **porter** té un nom, un nivell mínim de reflexos (validat entre 1 i 75) i una direcció on es llançarà (també amb l'`enum`). Si es crea un porter bàsic (només nom), comença per defecte amb 50 de reflexos mínims (també es pot crear passant-li tots el valor inicials).
  * Té un mètode per entrenar (sense paràmetres) que augmenta els seus reflexos mínims de 3 en 3, sense superar mai el topall de 75. A més, té un mètode per decidir cap a on es tira (assigna aleatòriament un valor de l'`enum`) i un mètode per aturar, que retorna la força de la parada (un valor aleatori entre els seus reflexos mínims i 100).
 
  A tots els objectes hi ha d'haver-hi els seus getters-
  A TOTS ELS METODES, PER VEURE MILLOR PER ON PASSA FIQUEU SOUTS, QUE INDIQUIN UNA MICA QUE FA (IMPRIMINT LES VARIABLES RELLEVANTS DEL MÈTODE).
* **La dinàmica al `Main`:** Crearem un jugador i un porter, i farem un bucle de 5 penals. A cada llançament, el jugador entrena just abans de xutar, rep la direcció des del `Main-Jugador` i el porter tria la seva aleatòriament. Després, es comparen les direccions i les forces retornades pel xut i la parada: si és gol, s'suma al marcador i el porter entrena per millorar els seus reflexos de cara al següent penal (si l'atura, no entrena). Al final, es mostra el total de gols.

```text
=== COMENÇA LA TANDA DE 5 PENALS ===

--- Penal 1 ---
Lamine escalfa abans de xutar (Potència mín: 42)
Cap a on vols xutar? (esquerra / centre / dreta): esquerra
Lamine xuta a [esquerra] amb força 68
Joan Garcia es llança a [dreta] amb reflexos 74
GOOOOL!
Joan Garcia s'enfada pel gol i entrena reflexos (Nou mínim: 53)

--- Penal 2 ---
Lamine escalfa abans de xutar (Potència mín: 52)
Cap a on vols xutar? (esquerra / centre / dreta): centre
Lamine xuta a [centre] amb força 71
Joan Garcia es llança a [centre] amb reflexos 89
ATURADA de Joan Garcia! Com que l'ha parat, no necessita entrenar.

--- Penal 3 ---
Lamine escalfa abans de xutar (Potència mín: 62)
Cap a on vols xutar? (esquerra / centre / dreta): dreta
Lamine xuta a [dreta] amb força 84
Joan Garcia es llança a [dreta] amb reflexos 65
GOOOOL!
Joan Garcia s'enfada pel gol i entrena reflexos (Nou mínim: 56)

--- Penal 4 ---
Lamine escalfa abans de xutar (Potència mín: 72)
Cap a on vols xutar? (esquerra / centre / dreta): esquerra
Lamine xuta a [esquerra] amb força 92
Joan Garcia es llança a [centre] amb reflexos 78
GOOOOL!
Joan Garcia s'enfada pel gol i entrena reflexos (Nou mínim: 59)

--- Penal 5 ---
Lamine escalfa abans de xutar (Potència mín: 80)
Cap a on vols xutar? (esquerra / centre / dreta): dreta
Lamine xuta a [dreta] amb força 85
Joan Garcia es llança a [dreta] amb reflexos 91
ATURADA de Joan Garcia! Com que l'ha parat, no necessita entrenar.

=== FINAL DE LA TANDA ===
Resultat final: 3 gols de 5 penals.
```
