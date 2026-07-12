package fr.mbds.dijaben123.mealcompanion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import fr.mbds.dijaben123.mealcompanion.core.ui.theme.MealCompanionTheme
import fr.mbds.dijaben123.mealcompanion.meals.ui.navigation.MealNavHost

// @AndroidEntryPoint permet à Hilt d'injecter les dépendances des ViewModels
// obtenus via hiltViewModel() dans l'arbre Compose hébergé par cette Activity.
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MealCompanionTheme {
                MealNavHost()
            }
        }
    }
}
