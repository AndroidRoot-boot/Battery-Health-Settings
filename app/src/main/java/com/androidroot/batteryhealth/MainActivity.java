package com.androidroot.batteryhealth;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;

public class MainActivity extends Activity {
    private TextView level, status, health, voltage, temperature, technology;

    private final BroadcastReceiver receiver = new BroadcastReceiver() {
        @Override public void onReceive(Context context, Intent intent) {
            updateBattery(intent);
        }
    };

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(28), dp(22), dp(22));
        root.setBackgroundColor(0xFFF4F6FA);

        TextView heading = new TextView(this);
        heading.setText("Battery Health");
        heading.setTextSize(28);
        heading.setTextColor(0xFF172033);
        root.addView(heading, params());

        TextView sub = new TextView(this);
        sub.setText("Battery information reported by Android");
        sub.setTextSize(14);
        sub.setTextColor(0xFF647084);
        root.addView(sub, params());

        level = addRow(root, "Charge level");
        status = addRow(root, "Charging status");
        health = addRow(root, "Battery health");
        voltage = addRow(root, "Voltage");
        temperature = addRow(root, "Temperature");
        technology = addRow(root, "Battery technology");

        TextView note = new TextView(this);
        note.setText("\nMaximum capacity, peak performance and optimized charging are not exposed consistently by Android. They will be reported only if the device firmware provides a reliable supported interface. This app does not change system charging settings.");
        note.setTextSize(13);
        note.setTextColor(0xFF647084);
        root.addView(note, params());
        setContentView(root);

        Intent sticky = registerReceiver(receiver, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        if (sticky != null) updateBattery(sticky);
    }

    private TextView addRow(LinearLayout root, String label) {
        TextView view = new TextView(this);
        view.setText(label + "\nReading…");
        view.setTextSize(16);
        view.setTextColor(0xFF172033);
        view.setPadding(dp(15), dp(13), dp(15), dp(13));
        view.setBackgroundColor(0xFFFFFFFF);
        LinearLayout.LayoutParams p = params();
        p.topMargin = dp(11);
        root.addView(view, p);
        return view;
    }

    private void updateBattery(Intent i) {
        int raw = i.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
        int scale = i.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
        int s = i.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
        int h = i.getIntExtra(BatteryManager.EXTRA_HEALTH, -1);
        int mv = i.getIntExtra(BatteryManager.EXTRA_VOLTAGE, -1);
        int temp = i.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1);
        String tech = i.getStringExtra(BatteryManager.EXTRA_TECHNOLOGY);

        level.setText("Charge level\n" + (raw >= 0 && scale > 0 ? (raw * 100 / scale) + "%" : "Unavailable"));
        String state;
        switch (s) {
            case BatteryManager.BATTERY_STATUS_CHARGING: state = "Charging"; break;
            case BatteryManager.BATTERY_STATUS_FULL: state = "Full"; break;
            case BatteryManager.BATTERY_STATUS_DISCHARGING: state = "Discharging"; break;
            case BatteryManager.BATTERY_STATUS_NOT_CHARGING: state = "Not charging"; break;
            default: state = "Unknown";
        }
        status.setText("Charging status\n" + state);

        String healthText;
        switch (h) {
            case BatteryManager.BATTERY_HEALTH_GOOD: healthText = "Good"; break;
            case BatteryManager.BATTERY_HEALTH_OVERHEAT: healthText = "Overheat"; break;
            case BatteryManager.BATTERY_HEALTH_DEAD: healthText = "Dead"; break;
            case BatteryManager.BATTERY_HEALTH_OVER_VOLTAGE: healthText = "Over voltage"; break;
            case BatteryManager.BATTERY_HEALTH_UNSPECIFIED_FAILURE: healthText = "Unspecified failure"; break;
            default: healthText = "Unknown";
        }
        health.setText("Battery health\n" + healthText + " (Android status only; not capacity)");

        voltage.setText("Voltage\n" + (mv > 0 ? String.format(Locale.getDefault(), "%.3f V", mv / 1000.0) : "Unavailable"));
        temperature.setText("Temperature\n" + (temp >= 0 ? String.format(Locale.getDefault(), "%.1f °C", temp / 10.0) : "Unavailable"));
        technology.setText("Battery technology\n" + (tech == null || tech.isEmpty() ? "Unavailable" : tech));
    }

    private LinearLayout.LayoutParams params() {
        return new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }
    private int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override protected void onDestroy() {
        try { unregisterReceiver(receiver); } catch (IllegalArgumentException ignored) { }
        super.onDestroy();
    }
}
