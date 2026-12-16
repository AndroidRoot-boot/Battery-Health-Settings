# Battery Health Settings

Android battery-health companion project for the TECLAST P30T ROW (Android 16).

## Current stage

This repository begins with a safe, standalone Android app foundation. It can display battery information exposed by Android, such as charge level, charging status, voltage, temperature, and battery technology.

**Important:** Installing a normal APK cannot add a page inside Android's built-in Settings app. A true Settings > Battery integration requires changes to the device's system Settings app / firmware and a compatible build. This project does not modify system partitions or claim to enable unsupported charging features.

## Planned features

- Battery charge level and charging state.
- Battery voltage, temperature, and technology when Android exposes them.
- Maximum capacity only when the device provides a trustworthy capacity/health source. Otherwise show “Unavailable”.
- Peak performance status only when supported by the firmware. Otherwise show “Not supported”.
- Optimized charging status only when a supported system interface exists. The app must not pretend to toggle it.

## Build

Open this project in Android Studio and build the `app` module. The project uses a standard Android Gradle setup.

## Device notes

Target device: TECLAST P30T ROW, Android 16, Unisoc T606. Device-specific battery health and charging controls must be verified on the actual firmware.


## Termux command

A Termux command named `battery` is available in `termux/battery`. For local installation from a cloned repository, see [termux/README.md](termux/README.md).

The command reads battery values through Termux:API. The requested `battery info -l UID1000` mode is diagnostic output only; it does not run as Android system UID 1000 or bypass permissions.

A direct `pkg install battery` requires a built and published Termux APT package repository. This project is not yet published in the official Termux package repository.
