package com.fitnesscalc.fitwell;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Ideal_body_weight extends AppCompatActivity {
    EditText edid1,edid2;
    CardView calculate;
    String[] items={"Male","Female"};
    AutoCompleteTextView auto_completetext;
    ArrayAdapter<String> adapterItems;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ideal_body_weight);

        edid1=findViewById(R.id.edid1);
        edid2=findViewById(R.id.edid2);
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
//--------------------------------------------------------------------------------------------------
        auto_completetext=findViewById(R.id.auto_completetext);

        adapterItems = new ArrayAdapter<String>(this,R.layout.list_item,items);

        auto_completetext.setAdapter(adapterItems);

        auto_completetext.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String item = parent.getItemAtPosition(position).toString();

                if (item.equals("Male")){
                    calculate.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            if(edid1.length()>0 && edid2.length()>0){
                                String sfeet=edid1.getText().toString();
                                String sinch=edid2.getText().toString();

                                float feet=Float.parseFloat(sfeet);
                                float inch=Float.parseFloat(sinch);

                                float height= (float) (feet*12+inch);

                                double Idea_weight = 50 + 2.3 * (height - 60);
                                String formattedIdeal_Weight = String.format("%.2f", Idea_weight);


                                String pass= String.valueOf(formattedIdeal_Weight);

                                Intent intent = new Intent(Ideal_body_weight.this, Idealbody_weight_result.class);
                                intent.putExtra("message_key",pass);
                                startActivity(intent);
                            }else {
                                edid1.setError("Invalid");
                                edid2.setError("Invalid");
                            }
                        }
                    });
                }

                else if (item.equals("Female")) {
                    calculate.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            if (edid1.length()>0 && edid2.length()>0) {

                                String sfeet=edid1.getText().toString();
                                String sinch=edid2.getText().toString();

                                float feet=Float.parseFloat(sfeet);
                                float inch=Float.parseFloat(sinch);

                                float height= (float) (feet*12+inch);
                                double Idea_weight = 45.5 + 2.3 * (height - 60);
                                String formattedIdeal_Weight = String.format("%.2f", Idea_weight);



                                String pass= String.valueOf(formattedIdeal_Weight);

                                Intent intent = new Intent(Ideal_body_weight.this, Idealbody_weight_result.class);
                                intent.putExtra("message_key",pass);
                                startActivity(intent);

                            }else {
                                edid1.setError("Invalid");
                                edid2.setError("Invalid");
                            }
                        }
                    });
                }
            }
        });
    }
    //----------------------------------------------------------------------------------------------

    protected void onResume() {
        super.onResume();
        edid1.setText("");
        edid2.setText("");
        // Clear the EditText input
    }

    }
