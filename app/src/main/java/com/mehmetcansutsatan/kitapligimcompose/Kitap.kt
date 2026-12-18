package com.mehmetcansutsatan.kitapligimcompose

data class Kitap(
    val id: Int,
    val ad: String,
    val yazar: String,
    val tur: String,
    val sayfaSayisi: Int,
    val okunanSayfa: Int = 0,
    val puan: Int? = null
) {
    fun okunduMu(): Boolean {
        return okunanSayfa >= sayfaSayisi && sayfaSayisi > 0
    }
}
