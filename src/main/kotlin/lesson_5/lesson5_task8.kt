package org.example.lesson_5

import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.jsoup.select.Elements

fun main() {

    val doc: Document =
        Jsoup.connect("https://mybook.ru/author/duglas-adams/avtostopom-po-galaktike-restoran-u-konca-vselennoj/citations/")
            .get()

    val quotes: Elements = doc.select("#__next .sc-2aegk7-2")

    quotes.forEach { element ->
        println(element.text() + "\n")
    }

}