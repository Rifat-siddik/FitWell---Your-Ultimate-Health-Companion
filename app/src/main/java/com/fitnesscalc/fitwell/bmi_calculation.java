package com.fitnesscalc.fitwell;

import static androidx.fragment.app.FragmentManager.TAG;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

public class bmi_calculation extends AppCompatActivity {
    EditText edid1,edid2,edid3;
    CardView calculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi_calculation);


        edid1=findViewById(R.id.edid1);
        edid2=findViewById(R.id.edid2);
        edid3=findViewById(R.id.edid3);
        calculate=findViewById(R.id.calculate);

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

        calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(edid1.length()>0 && edid2.length()>0 && edid3.length()>0){
                    String sfeet=edid1.getText().toString();
                    String sinch=edid2.getText().toString();
                    String swight=edid3.getText().toString();

                    float feet=Float.parseFloat(sfeet);
                    float inch=Float.parseFloat(sinch);
                    float wight=Float.parseFloat(swight);

                    float hight=(float) (feet*0.3048+inch*0.0254);
                    float BMI=wight/(hight*hight);
                    String formattedBMI = String.format("%.2f", BMI);

                    String pass= String.valueOf(formattedBMI);

                    Intent intent = new Intent(bmi_calculation.this, bmi_result.class);
                    intent.putExtra("message_key",pass);
                    startActivity(intent);

                }else {
                    edid1.setError("Invalid");
                    edid2.setError("Invalid");
                    edid3.setError("Invalid");
                }
            }
        });


    }
    //----------------------------------------------------------------------------------------------
    protected void onResume() {
        super.onResume();
        edid1.setText("");
        edid2.setText("");
        edid3.setText("");

        // Clear the EditText input
    }

}