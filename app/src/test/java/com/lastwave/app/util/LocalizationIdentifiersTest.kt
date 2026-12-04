package com.lastwave.app.util

import com.lastwave.app.ui.navigation.Screen
import com.lastwave.app.ui.settings.SongSortOption
import org.junit.Assert.assertEquals
import org.junit.Test

/** These operations must remain usable without initializing Android resources. */
class LocalizationIdentifiersTest {
    @Test fun routesAreStableWithoutAnApplicationContext() {
        assertEquals("home", Screen.Home.route)
        assertEquals("settings", Screen.Settings.route)
        assertEquals("search", Screen.Search.createRoute())
        assertEquals("jam", Screen.Jam.createRoute())
    }

    @Test fun persistedSortIdsDoNotResolveLocalizedLabels() {
        assertEquals("title_az", SongSortOption.TITLE_AZ.id)
        assertEquals(SongSortOption.TITLE_AZ, SongSortOption.fromId("title_az"))
    }
}
