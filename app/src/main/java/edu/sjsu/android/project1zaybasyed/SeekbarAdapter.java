package edu.sjsu.android.project1zaybasyed;

import android.widget.SeekBar;

public interface SeekbarAdapter extends SeekBar.OnSeekBarChangeListener {

    @Override
    default void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override
    default void onStopTrackingTouch(SeekBar seekBar) {
    }

    @Override
    default void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        System.out.println("Progress changed to: " + progress);
    }
}
