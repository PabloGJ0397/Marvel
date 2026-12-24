package edu.pablogj0397.marvelapp.core.extension

import android.widget.ImageView
import coil.load

fun ImageView.loadUrl(url: String) {
    this.load(url)
}