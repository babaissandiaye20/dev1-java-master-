# Devoir 1 — Catalogue e-commerce

Premier livrable du cours Java. On pose les fondations d'un moteur
e-commerce en Java pur (JDK 17). Pas de Lombok, pas de Spring,
consigne du prof respectee.

## Ce qu'il y a dedans

- `Money` : value object pour un prix. Record immuable, seules les
  devises `FCFA` et `EUR` sont acceptees.
- `SKU` : reference produit, validee par regex (3 lettres majuscules,
  un tiret, 4 a 6 chiffres).
- `Product` : l'entite du catalogue. UUID genere au constructeur, pas
  de setter public, une methode `applyDiscount` pour les remises.
- `InvalidCurrencyException` : exception metier dediee aux problemes
  de devise.
- `ValidationRule<T>` : petite brique generique pour factoriser les
  invariants. Utilisee par les 3 classes ci-dessus.
- `Main` : prouve qu'on ne peut pas creer un `Product` avec des valeurs
  absurdes, ni abuser de `applyDiscount`.

## Pourquoi `ValidationRule`

Dans les trois VOs, on retrouvait la meme structure : un predicat
("est-ce que c'est casse ?") + une exception a lever. Plutot que de
recopier des `if/throw` partout, j'ai extrait ca dans un petit record
generique et les invariants sont declares sous forme de liste.

Ajouter une nouvelle regle = une ligne dans la liste `RULES`. Le
constructeur ne change pas.

Pour `Money.add` et `Product.applyDiscount` j'ai garde des `if/throw`
classiques : une ou deux verifications seulement, le pattern alourdit
plus qu'il ne simplifie a cette echelle.

## Regle d'or respectee

"Un objet instancie est valide a 100 %". Toutes les verifications
passent avant la moindre assignation de champ. Si un invariant casse,
le constructeur leve une exception et aucun objet n'existe.

## Compiler et lancer

```bash
javac -d out src/*.java
java  -cp out Main
```

Sortie attendue : uniquement des `[OK]`. Un `[FAIL]` voudrait dire
qu'une validation laisse passer quelque chose qu'elle ne devrait pas.

## Note sur l'enonce

L'exemple de SKU donne par le prof, `FUr-10204`, contient un `r`
minuscule, alors que le texte dit "3 lettres majuscules". J'ai suivi
le texte, ma regex n'accepte donc que les majuscules. `FUr-10204`
echouera, `TEC-999999` passera.
