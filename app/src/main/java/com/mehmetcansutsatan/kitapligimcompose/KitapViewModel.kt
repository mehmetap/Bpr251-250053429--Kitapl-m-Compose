package com.mehmetcansutsatan.kitapligimcompose

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class KitapViewModel : ViewModel() {

    private val _kitaplar = mutableStateListOf(
        Kitap(1, "Suç ve Ceza", "Dostoyevski", "Roman", 400, 0, null),
        Kitap(2, "Sefiller", "Victor Hugo", "Roman", 500, 0, null),
        Kitap(3, "Nutuk", "Mustafa Kemal Atatürk", "Tarih", 600, 200, null),
        Kitap(4, "Kuyucaklı Yusuf", "Sabahattin Ali", "Roman", 220, 110, null),
        Kitap(5, "Simyacı", "Paulo Coelho", "Felsefe", 184, 184, 5),
        Kitap(6, "Yabancı", "Albert Camus", "Felsefe", 120, 120, 4),
        Kitap(7, "Şeker Portakalı", "Jose Mauro", "Roman", 200, 50, null),
        Kitap(8, "Korku", "Stefan Zweig", "Roman", 96, 96, 5)
    )

    val kitaplar: List<Kitap> get() = _kitaplar

    var secilenTur by mutableStateOf("Tümü")
        private set

    private var sonrakiId = 9

    val turler: List<String>
        get() = listOf("Roman", "Tarih", "Felsefe", "Bilim Kurgu", "Şiir")

    fun turSec(tur: String) {
        secilenTur = tur
    }

    fun gecerliKitaplariGetir(): List<Kitap> {
        return if (secilenTur == "Tümü") {
            _kitaplar.toList()
        } else {
            _kitaplar.filter { it.tur == secilenTur }
        }
    }

    fun kitapBul(id: Int): Kitap? {
        return _kitaplar.find { it.id == id }
    }

    fun kitapEkle(ad: String, yazar: String, tur: String, sayfaSayisi: Int): Int {
        val yeniId = sonrakiId++
        val yeniKitap = Kitap(
            id = yeniId,
            ad = ad.trim(),
            yazar = yazar.trim(),
            tur = tur,
            sayfaSayisi = sayfaSayisi,
            okunanSayfa = 0,
            puan = null
        )
        _kitaplar.add(yeniKitap)
        return yeniId
    }

    fun okunanSayfaGuncelle(id: Int, okunan: Int) {
        val index = _kitaplar.indexOfFirst { it.id == id }
        if (index != -1) {
            val kitap = _kitaplar[index]
            val sinirliOkunan = okunan.coerceIn(0, kitap.sayfaSayisi)
            val yeniPuan = if (sinirliOkunan < kitap.sayfaSayisi) null else kitap.puan
            _kitaplar[index] = kitap.copy(okunanSayfa = sinirliOkunan, puan = yeniPuan)
        }
    }

    fun puanVer(id: Int, puan: Int) {
        val index = _kitaplar.indexOfFirst { it.id == id }
        if (index != -1) {
            val kitap = _kitaplar[index]
            if (kitap.okunduMu()) {
                val gecerliPuan = puan.coerceIn(1, 5)
                _kitaplar[index] = kitap.copy(puan = gecerliPuan)
            }
        }
    }

    fun kitapSil(id: Int) {
        _kitaplar.removeAll { it.id == id }
    }
}
