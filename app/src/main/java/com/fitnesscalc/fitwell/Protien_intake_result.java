package com.fitnesscalc.fitwell;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;

public class Protien_intake_result extends AppCompatActivity {

    TextView received;
    AdView adView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_protien_intake_result);

        received=findViewById(R.id.received);
        adView=findViewById(R.id.adView);

        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);

        //--------------------------------------------------------------------------------------------------
        Toolbar toolbar = findViewById(R.id.tool_bar);
        setSupportActionBar(toolbar);

        // Enable the "Back" button
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        // Handle back button click
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
//--------------------------------------------------------------------------------------------------

        Intent intent = getIntent();
        String sum = intent.getStringExtra("message_key");
        received.setText(" Your body need protein"+"\n"+sum+" grams/day ");

    }
}