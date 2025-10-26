package com.wtc.sprint1.ui.campaign

import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.wtc.sprint1.data.model.CampaignAction

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CampaignScreen(
    viewModel: CampaignViewModel = hiltViewModel(),
    onNavigateUp: () -> Unit
) {
    val campaign by viewModel.campaign.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(campaign?.title ?: "Campanha") })
        }
    ) { paddingValues ->
        campaign?.let {
            CampaignContent(
                modifier = Modifier.padding(paddingValues),
                campaign = it
            )
        }
    }
}

@Composable
private fun CampaignContent(
    modifier: Modifier = Modifier,
    campaign: com.wtc.sprint1.data.model.CampaignTemplate
) {
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = campaign.body, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(16.dp))
        AsyncImage(
            model = campaign.image,
            contentDescription = "Imagem da campanha",
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.height(16.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            campaign.actions.forEach { action ->
                ActionButton(action = action) {
                    Log.d("WTC", "Action clicked: ${action.url}")
                    if (action.type == "link") {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(action.url))
                        context.startActivity(intent)
                    }
                    // O deeplink pode ser tratado na navegação principal
                }
            }
        }
    }
}

@Composable
private fun ActionButton(action: CampaignAction, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = action.label)
    }
}
