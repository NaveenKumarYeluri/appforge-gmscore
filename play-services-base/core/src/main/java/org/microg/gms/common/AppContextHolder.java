/*
 * SPDX-FileCopyrightText: 2026 AppForge
 * SPDX-License-Identifier: Apache-2.0
 */
package org.microg.gms.common;

import android.content.Context;

/**
 * Holds the microG application context for Binder services that are created
 * without a constructor argument (notably the GoogleCertificates service).
 *
 * Initialized from an early ContentProvider, which runs before client binders.
 */
public final class AppContextHolder {
    private static volatile Context applicationContext;

    private AppContextHolder() {
    }

    public static void init(Context context) {
        if (context != null && applicationContext == null) {
            applicationContext = context.getApplicationContext();
        }
    }

    public static Context get() {
        return applicationContext;
    }
}
