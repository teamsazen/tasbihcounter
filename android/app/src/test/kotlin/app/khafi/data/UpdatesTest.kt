package app.khafi.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class UpdatesTest {
    @Test
    fun `takes our apk from the old and the new repository name`() {
        for (repository in listOf("tasbih-counter", "tasbihcounter")) {
            val apk = "https://github.com/teamsazen/$repository/releases/download/v1.3.0/Tasbih-Counter-1.3.0-8.apk"
            assertEquals(apk, apkIn(listOf("https://github.com/teamsazen/$repository/releases/download/v1.3.0/notes.txt", apk)))
        }
    }

    @Test
    fun `takes nothing from anywhere else`() {
        assertNull(
            apkIn(
                listOf(
                    "https://github.com/someone/tasbihcounter/releases/download/v1.3.0/a.apk",
                    "https://github.com/teamsazen/tasbihcounter-other/releases/download/v1.3.0/a.apk",
                    "http://github.com/teamsazen/tasbihcounter/releases/download/v1.3.0/a.apk",
                ),
            ),
        )
        assertNull(apkIn(emptyList()))
    }
}
