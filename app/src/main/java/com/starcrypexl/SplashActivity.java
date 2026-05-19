package com.starcrypexl;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;


public class SplashActivity extends AppCompatActivity {
	private ImageView splashImage;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);

		setContentView(R.layout.ss);

		splashImage = findViewById(R.id.splashImage);


//		// 🔥 Load GIF using Glide
//		Glide.with(this)
//				.asGif()
//				.load(R.drawable.splash) // put gif in drawable
//				.into(splashImage);

		// ⏳ Delay before moving to MainActivity
		new Handler(Looper.getMainLooper()).postDelayed(() -> {
			startActivity(new Intent(SplashActivity.this, MainActivity.class));
			finish();
		}, 1000); // adjust duration

	}

	private void setBlackStatusBar() {
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
			Window window = getWindow();
			window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
			window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
			window.setStatusBarColor(Color.BLACK);
		}
	}

}