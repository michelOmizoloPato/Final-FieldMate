package com.fieldmate.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.fieldmate.app.presentation.navigation.NavGraph
import com.fieldmate.app.presentation.theme.FieldMateTheme
import com.fieldmate.app.util.FixPublicFieldMigration
import com.fieldmate.app.util.FixTimestampMigration
import com.google.firebase.firestore.FirebaseFirestore
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FieldMateTheme {
                Surface(modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background) {

                    val navController = rememberNavController()
                    NavGraph(navController = navController)

                    LaunchedEffect(Unit) {
                        launch(Dispatchers.IO) {
                            FixTimestampMigration.fixAllTeams(firestore)
                            FixPublicFieldMigration.fixAllTeams(firestore)
                        }
                    }
                }
            }
        }
    }
}