// Copyright 2026, AsteriskBOX contributors
// SPDX-License-Identifier: GPL-3.0

package features.updater

import android.content.Intent
import app.navigation.Navigator
import app.navigation.Route
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppUpdateNavigationTest {
    @Test
    fun handlesOnlyFreshUpdateNotificationTaps() {
        val action = AppUpdateNotifier.ActionOpenAbout
        val flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        assertTrue(isUpdateNotification(action, flags))
        assertFalse(isUpdateNotification(action, flags or Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY))
        assertFalse(isUpdateNotification(Intent.ACTION_MAIN, flags))
        assertFalse(isUpdateNotification(null, flags))
    }

    @Test
    fun waitsForTheEditorEvenWhenAnotherPageCoversIt() {
        val editor = Route.OutboundEdit()
        val navigator = Navigator(mutableListOf(Route.Main, editor, Route.CoreLogs))
        assertFalse(navigator.canOpenAppUpdatePage())
        navigator.pop()
        assertFalse(navigator.canOpenAppUpdatePage())
        navigator.pop()
        assertTrue(navigator.canOpenAppUpdatePage())
    }

    @Test
    fun repeatedTapsOpenOneAboutPageAndReturnHome() {
        val navigator = Navigator(mutableListOf(Route.Main, Route.NetworkMonitor))
        navigator.openAppUpdatePage()
        navigator.openAppUpdatePage()
        assertEquals(listOf(Route.Main, Route.About), navigator.backStack)
    }
}
