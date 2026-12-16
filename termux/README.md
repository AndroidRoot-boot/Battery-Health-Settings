# Termux command

The command is named `battery`. It reads values through Termux:API and displays only values actually reported by Android.

## Local installation (from a cloned repository)

```bash
bash termux/install-local.sh
```

Then run:

```bash
battery
battery info
battery info -l UID1000
```

Install the Termux:API Android companion app as well as the `termux-api` package. Both Termux apps should come from the same trusted distribution source.

## About UID1000

`UID1000` is Android's system UID. The option `battery info -l UID1000` is a diagnostic display mode only: it prints the actual Termux process UID and labels the requested system-UID view. It does not impersonate UID1000, bypass Android permissions, or grant root/system access.

## Values that may be unavailable

Standard Termux:API does not reliably expose maximum battery capacity, peak-performance capability, or optimized-charging controls on every device. These are shown as unavailable unless a verified device-specific interface is added. No percentages or ON/OFF states are fabricated.

## About `pkg install battery`

A direct `pkg install battery` command works only after this project is built as a Termux `.deb` package and published in an APT repository configured by the user. This repository currently provides the command and local installer; it is not yet published in the official Termux package repository.
