package fr.mbds.dijaben123.mealcompanion

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

// Point d'entrée du graphe de dépendances Hilt : déclenche la génération du
// SingletonComponent au démarrage du processus.
@HiltAndroidApp
class MealCompanionApp : Application()
