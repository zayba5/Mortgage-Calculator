package edu.sjsu.android.project1zaybasyed;

import android.widget.SeekBar;

public interface SeekbarAdapter extends SeekBar.OnSeekBarChangeListener {

    @Override
    default void onStartTrackingTouch(SeekBar seekBar) {
        // Optional: Add custom logic when tracking starts
    }

    @Override
    default void onStopTrackingTouch(SeekBar seekBar) {
        // Optional: Add custom logic when tracking stops
    }

    @Override
    default void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        // Logic to handle progress changes
        // Example:
        System.out.println("Progress changed to: " + progress);
    }
}
