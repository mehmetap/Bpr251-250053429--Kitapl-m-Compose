package com.mehmetcansutsatan.kitapligimcompose.ekranlar

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mehmetcansutsatan.kitapligimcompose.KitapViewModel
import com.mehmetcansutsatan.kitapligimcompose.R
import com.mehmetcansutsatan.kitapligimcompose.bilesenler.PuanSecici

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetayEkrani(
    kitapId: Int,
    viewModel: KitapViewModel,
    onGeriDon: () -> Unit
) {
    val context = LocalContext.current
    val kitap = viewModel.kitapBul(kitapId)

    if (kitap == null) {
        LaunchedEffect(Unit) {
            Toast.makeText(context, context.getString(R.string.kitap_bulunamadi), Toast.LENGTH_SHORT).show()
            onGeriDon()
        }
        return
    }

    var okunanSayfaInput by remember(kitap.id, kitap.okunanSayfa) {
        mutableStateOf(kitap.okunanSayfa.toString())
    }
    var sayfaHata by remember { mutableStateOf(false) }

    val yuzde = if (kitap.sayfaSayisi > 0) {
        (kitap.okunanSayfa * 100) / kitap.sayfaSayisi
    } else 0

    val durumMesaji = when {
        yuzde >= 100 -> stringResource(R.string.durum_tebrikler)
        yuzde in 50..99 -> stringResource(R.string.durum_yariyi_gectin)
        yuzde in 1..49 -> stringResource(R.string.durum_guzel)
        kitap.okunanSayfa > 0 -> stringResource(R.string.durum_guzel)
        else -> stringResource(R.string.durum_baslamadi)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.detay_baslik), fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onGeriDon) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Geri")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        viewModel.kitapSil(kitap.id)
                        Toast.makeText(context, "Kitap silindi", Toast.LENGTH_SHORT).show()
                        onGeriDon()
                    }) {
                        Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.sil), tint = MaterialTheme.colorScheme.error)
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = kitap.ad,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = kitap.yazar,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.secondaryContainer
            ) {
                Text(
                    text = kitap.tur,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }

            Text(
                text = stringResource(R.string.sayfa_durumu, kitap.okunanSayfa, kitap.sayfaSayisi, yuzde),
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = durumMesaji,
                fontSize = 14.sp,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.primary
            )

            HorizontalDivider()

            // Sayfa Güncelleme Bölümü
            Text(
                text = stringResource(R.string.okunan_sayfa_hint),
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = okunanSayfaInput,
                    onValueChange = {
                        okunanSayfaInput = it
                        sayfaHata = false
                    },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = sayfaHata,
                    singleLine = true,
                    label = { Text(stringResource(R.string.okunan_sayfa_hint)) }
                )

                Button(
                    onClick = {
                        val yeniSayfa = okunanSayfaInput.toIntOrNull()
                        if (yeniSayfa == null || yeniSayfa !in 0..kitap.sayfaSayisi) {
                            sayfaHata = true
                        } else {
                            sayfaHata = false
                            viewModel.okunanSayfaGuncelle(kitap.id, yeniSayfa)
                            Toast.makeText(context, "Sayfa güncellendi", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier.align(Alignment.CenterVertically)
                ) {
                    Text(stringResource(R.string.guncelle))
                }
            }

            if (sayfaHata) {
                Text(
                    text = stringResource(R.string.hata_gecerli_sayfa, kitap.sayfaSayisi),
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 12.sp
                )
            }

            HorizontalDivider()

            // Puanlama Bölümü
            PuanSecici(
                secilenPuan = kitap.puan,
                aktifMi = kitap.okunduMu()
            ) { puan ->
                viewModel.puanVer(kitap.id, puan)
                Toast.makeText(context, "Puan kaydedildi", Toast.LENGTH_SHORT).show()
            }

            HorizontalDivider()

            // Paylaş ve Web'de Ara Butonları
            Button(
                onClick = {
                    val mesaj = context.getString(R.string.oner_mesaj, kitap.ad, kitap.yazar)
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, mesaj)
                    }
                    try {
                        context.startActivity(Intent.createChooser(intent, context.getString(R.string.oner_chooser)))
                    } catch (e: ActivityNotFoundException) {
                        Toast.makeText(context, context.getString(R.string.uygulama_bulunamadi), Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.oner))
            }

            OutlinedButton(
                onClick = {
                    val url = "https://www.google.com/search?q=" + Uri.encode(kitap.ad)
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    try {
                        context.startActivity(intent)
                    } catch (e: ActivityNotFoundException) {
                        Toast.makeText(context, context.getString(R.string.uygulama_bulunamadi), Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.ara_internet))
            }
        }
    }
}
