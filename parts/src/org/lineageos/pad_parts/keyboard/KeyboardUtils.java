/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.pad_parts.keyboard;

import android.content.Context;
import android.util.Log;

import org.lineageos.pad_parts.utils.SettingsUtils;

import vendor.xiaomi_enuma.peripherals.V1_0.IPeripherals;

public class KeyboardUtils {

    private static final String TAG = "KeyboardUtils";
    private static final boolean DEBUG = true;

    /** Applies the persisted keyboard setting to the HAL. */
    public static boolean applyKeyboardSetting(Context context) {
        final boolean enabled = SettingsUtils.isSettingEnabled(
                context, SettingsUtils.KEYBOARD_ENABLE);
        return enableKeyboard(enabled);
    }

    protected static boolean enableKeyboard(boolean enable) {
        boolean result = false;
        try {
            IPeripherals peripherals = IPeripherals.getService();
            result = peripherals.setKeyboardEnable(enable);
        } catch (Exception e) {
            if (DEBUG) Log.e(TAG, e.toString());
        }

        if (DEBUG) Log.d(TAG, String.format("setKeyboardEnable flag: %b, result: %b", enable, result));
        return result;
    }

}
