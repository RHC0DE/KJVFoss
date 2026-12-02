package com.kjvfoss.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class BibleDataTest {
  private val bible = BibleData(
    books = listOf("Genesis", "John"),
    chapters = listOf(
      BibleChapter(
        book = "Genesis",
        number = 1,
        verses = (1..6).map { Verse("Genesis", 1, it, "Verse $it") },
      ),
      BibleChapter(
        book = "John",
        number = 1,
        verses = (1..6).map { Verse("John", 1, it, "Verse $it") },
      ),
    ),
  )

  @Test
  fun exactReferenceReturnsOneVerse() {
    assertEquals(listOf(1), bible.versesForReference("Genesis 1:1")?.map(Verse::number))
  }

  @Test
  fun verseRangeReturnsOnlyRequestedVerses() {
    assertEquals(
      listOf(1, 2, 3, 4, 5),
      bible.versesForReference("john 1:1-5")?.map(Verse::number),
    )
  }

  @Test
  fun invalidOrReversedReferencesDoNotMatch() {
    assertNull(bible.versesForReference("Genesis 1:1-7"))
    assertNull(bible.versesForReference("Genesis 1:5-2"))
    assertNull(bible.versesForReference("Genesis 2:1"))
  }
}
