package com.wtc.sprint1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.wtc.sprint1.ui.campaign.CampaignScreen
import com.wtc.sprint1.ui.conversation.ConversationScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "conversation") {
                    composable("conversation") {
                        ConversationScreen(
                            onNavigateToCampaign = { messageId ->
                                navController.navigate("campaign/$messageId")
                            }
                        )
                    }
                    composable(
                        route = "campaign/{messageId}",
                        arguments = listOf(navArgument("messageId") { type = NavType.LongType })
                    ) {
                        CampaignScreen(
                            onNavigateUp = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
