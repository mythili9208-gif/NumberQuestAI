package com.mythilinumberquestai;

import android.content.Context;
import android.media.MediaPlayer;

public class SoundManager {
    private Context context;
    private MediaPlayer winSound;
    private MediaPlayer loseSound;
    private MediaPlayer timeoutSound;

    public SoundManager(Context context) {
        this.context = context;

        winSound = MediaPlayer.create(context, R.raw.win);
        loseSound = MediaPlayer.create(context, R.raw.lose);
        timeoutSound = MediaPlayer.create(context, R.raw.timeout);
    }

    public void playWinSound() {

        if (winSound != null && isSoundEnabled()) {
            winSound.start();
        }

    }

    public void playLoseSound() {

        if (loseSound != null && isSoundEnabled()) {
            loseSound.start();
        }

    }

    public void playTimeoutSound() {

        if (timeoutSound != null && isSoundEnabled()) {
            timeoutSound.start();
        }

    }

    private boolean isSoundEnabled() {

        return context
                .getSharedPreferences("Settings", Context.MODE_PRIVATE)
                .getBoolean("SoundEnabled", true);

    }

    public void release() {

        if (winSound != null) {
            winSound.release();
            winSound = null;
        }

        if (loseSound != null) {
            loseSound.release();
            loseSound = null;
        }

        if (timeoutSound != null) {
            timeoutSound.release();
            timeoutSound = null;
        }
    }
}