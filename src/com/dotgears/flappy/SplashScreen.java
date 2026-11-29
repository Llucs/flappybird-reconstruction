package com.dotgears.flappy;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import com.dotgears.GameActivity;
import com.dotgears.flappybird.R;

public class SplashScreen extends Activity {
    private static int SPLASH_DELAY = 2000;

    class SplashTransition implements Runnable {
        @Override
        public void run() {
            final Intent intent = new Intent(SplashScreen.this, GameActivity.class);
            startActivity(intent);
            finish();
        }
    }

    @Override
    protected void onCreate(final Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        new Handler().postDelayed(new SplashTransition(), SPLASH_DELAY);
    }
}
