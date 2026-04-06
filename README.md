# Lab 4 : Dashboard "Manipulation de Fragments"

Ce projet est la réalisation du **Lab 4 - Programmation Mobile (Android)**. 
L'objectif est de maîtriser la navigation fluide sans rechargement d'activité en utilisant l'architecture des `Fragments`. Le projet a été personnalisé sous forme de tableau de bord de monitoring serveur.

## Compétences techniques validées
- **Architecture d'interface :** Remplacement d'une vue dynamique au sein d'un `FrameLayout` avec `FragmentManager` et `FragmentTransaction`.
- **Expérience Utilisateur (UX) :** Utilisation de `addToBackStack()` pour permettre une navigation naturelle avec le bouton "Retour" du téléphone sans quitter l'application.
- **Gestion du Cycle de Vie :** Implémentation de `onSaveInstanceState()` pour sauvegarder l'état des composants (comme la valeur de la `SeekBar`) et éviter la perte de données lors de la rotation de l'écran.
- **Composants interactifs :** Utilisation et écoute d'une jauge `SeekBar` (`setOnSeekBarChangeListener`) avec mise à jour du texte en temps réel.

## 📹 Démonstration Vidéo
*Aperçu de la navigation entre l'outil de Scan et le monitoring des Ressources, incluant la conservation des données à la rotation de l'écran :*

https://github.com/user-attachments/assets/c980b336-2cdf-46c7-8f7e-3bfcfe4fc274

