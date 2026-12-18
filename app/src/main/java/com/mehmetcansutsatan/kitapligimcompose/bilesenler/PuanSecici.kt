package com.mehmetcansutsatan.kitapligimcompose.bilesenler

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mehmetcansutsatan.kitapligimcompose.R

@Composable
fun PuanSecici(
    secilenPuan: Int?,
    aktifMi: Boolean,
    onPuanSecildi: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = stringResource(R.string.puan_baslik),
            style = MaterialTheme.typography.titleSmall,
            color = if (aktifMi) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            for (puan in 1..5) {
                val secili = (secilenPuan == puan)
                Button(
                    onClick = { onPuanSecildi(puan) },
                    enabled = aktifMi,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (secili) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = if (secili) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 2.dp)
                ) {
                    Text(text = puan.toString())
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PuanSeciciPreview() {
    MaterialTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            PuanSecici(secilenPuan = 4, aktifMi = true) {}
            Spacer(modifier = Modifier.height(16.dp))
            PuanSecici(secilenPuan = null, aktifMi = false) {}
        }
    }
}
