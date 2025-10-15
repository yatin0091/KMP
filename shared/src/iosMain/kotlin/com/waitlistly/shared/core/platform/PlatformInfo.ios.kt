package com.waitlistly.shared.core.platform

import platform.Foundation.NSBundle
import platform.UIKit.UIDevice

actual fun platformInfo(): PlatformInfo = PlatformInfo(
    platformName = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion,
    appVersion = NSBundle.mainBundle.infoDictionary?.get("CFBundleShortVersionString") as? String ?: "0.1.0",
)
