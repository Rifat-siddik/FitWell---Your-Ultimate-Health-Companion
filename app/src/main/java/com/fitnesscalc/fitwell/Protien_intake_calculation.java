package com.fitnesscalc.fitwell;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Protien_intake_calculation extends AppCompatActivity {

    EditText edid1;
    CardView calculate;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_protien_intake_calculation);

        edid1=findViewById(R.id.edid1);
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

                if(edid1.length()>0){
                    String sweight=edid1.getText().toString();

                    float weight=Float.parseFloat(sweight);

                    float Water_intake= (float) (weight*0.8);
                    String formatted_waterintake = String.format("%.2f", Water_intake);



                    String pass= String.valueOf(formatted_waterintake);

                    Intent intent = new Intent(Protien_intake_calculation.this, Protien_intake_result.class);
                    intent.putExtra("message_key",pass);
                    startActivity(intent);

                }else {
                    edid1.setError("Invalid");
                }
            }
        });
    }
    //----------------------------------------------------------------------------------------------
    protected void onResume() {
        super.onResume();
        edid1.setText("");

        // Clear the EditText input
    }
}