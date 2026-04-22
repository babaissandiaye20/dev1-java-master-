# Devoir 1 — Catalogue e-commerce

Premier livrable du cours Java. JDK 17, pas de Lombok, pas de Spring.

## Contenu

- `Money` : value object pour un prix. Record immuable, devises FCFA ou EUR.
- `SKU` : reference produit, validee par regex.
- `Product` : entite du catalogue. UUID au constructeur, pas de setter
  public, methode `applyDiscount`.
- `InvalidCurrencyException` : exception metier pour les devises.
- `ValidationRule<T>` : petite brique generique pour factoriser les
  invariants.
- `Main` : demo qui verifie qu'un `Product` rejette les valeurs absurdes.

## ValidationRule

Dans les trois VOs on avait la meme structure : un predicat + une exception
a lever. Plutot que de recopier des if/throw partout, je l'ai extrait dans
un record generique et les invariants sont declares sous forme de liste.

Pour `Money.add` et `Product.applyDiscount` j'ai garde des if/throw : une
ou deux verifications seulement, le pattern alourdit plus qu'il ne
simplifie.

## Compiler et lancer

    javac -d out src/*.java
    java  -cp out Main

La sortie doit donner uniquement des [OK].
