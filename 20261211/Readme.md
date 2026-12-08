# Exercici de Programació Orientada a Objectes (POO)

A partir del [projecte](A3-PlenarGots.zip) base pujat a la plataforma, realitza les següents tasques:

## 1. Modificacions a la classe `Got`
* **Mètode per omplir:** Crea un mètode que permeti afegir líquid al got. La quantitat de líquid s'ha de passar com a **paràmetre d'entrada**.
* **Mètode de comprovació:** Crea un segon mètode que indiqui si el got està ple o no (retornant un valor booleà, per exemple).

## 2. Implementació al `main`
* **Creació d'objectes:** Instància( o crea) tants objectes de tipus `Got` com vulguis.
* **Buidat de l'ampolla (Versió bàsica):** Aprofita el bucle existent per anar vessant el líquid de l'ampolla dins d'un got. Quan el got s'ompli, el programa ha de mostrar un avís per pantalla, però ha de continuar vessant aigua fins que l'ampolla quedi completament buida (tal com fa el codi actual).

## 3. Repte extra (Versió avançada no es obligatori, si realment no t'ha sortit els passos anteriors)
* Fes que, un cop s'ompli el primer got, el líquid de l'ampolla passi a omplir el **següent got** disponible, i així successivament.
* **Restricció:** Tot aquest procés s'ha de gestionar dins del **mateix bucle** que ja està construït. No pots afegir nous bucles, però sí que pots utilitzar estructures condicionals (`if` / `else`).
