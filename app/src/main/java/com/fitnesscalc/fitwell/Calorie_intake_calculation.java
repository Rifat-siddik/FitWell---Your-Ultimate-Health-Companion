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

public class Calorie_intake_calculation extends AppCompatActivity {
    EditText edid1,edid2,edid3,edid4;
    CardView calculate;
    String[] items={"Male","Female"};
    AutoCompleteTextView auto_completetext;
    ArrayAdapter<String> adapterItems;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calorie_intake_calculation);

        edid1=findViewById(R.id.edid1);
        edid2=findViewById(R.id.edid2);
        edid3=findViewById(R.id.edid3);
        edid4=findViewById(R.id.edid4);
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

        //------------------------------------------------------------------------------------------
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

                            if(edid1.length()>0 && edid2.length()>0 && edid3.length()>0 && edid4.length()>0){


                                String sage = edid1.getText().toString();
                                String sfeet = edid2.getText().toString();
                                String sinch = edid3.getText().toString();
                                String sweight = edid4.getText().toString();

                                float age = Float.parseFloat(sage);
                                float feet = Float.parseFloat(sfeet);
                                float inch = Float.parseFloat(sinch);
                                float weight = Float.parseFloat(sweight);

                                float hight = (float) (feet * 30.48 + inch * 2.54);
                                float BMR = (float) ((10 * weight) + (6.25 * hight) -(5 * age)+5);
                                float calorie= (float) (BMR*1.2);
                                String formattedcalorie = String.format("%.2f", calorie);

                                String pass= String.valueOf(formattedcalorie);

                                Intent intent = new Intent(Calorie_intake_calculation.this,Calorie_intake_result.class);
                                intent.putExtra("message_key",pass);
                                startActivity(intent);
                            }else {
                                edid1.setError("Invalid");
                                edid2.setError("Invalid");
                                edid3.setError("Invalid");
                                edid4.setError("Invalid");
                            }
                        }
                    });
                } else if(item.equals("Female")) {
                    //------------------------------------------------------------------------------
                    calculate.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            if(edid1.length()>0 && edid2.length()>0 && edid3.length()>0 && edid4.length()>0){

                                String sage = edid1.getText().toString();
                                String sfeet = edid2.getText().toString();
                                String sinch = edid3.getText().toString();
                                String sweight = edid4.getText().toString();

                                float age = Float.parseFloat(sage);
                                float feet = Float.parseFloat(sfeet);
                                float inch = Float.parseFloat(sinch);
                                float weight = Float.parseFloat(sweight);

                                float hight = (float) (feet * 30.48 + inch * 2.54);
                                float BMR = (float) ((10 * weight) + (6.25 * hight) -(5 * age)-161);
                                float caloriee= (float) (BMR*1.2);
                                String formattedcaloriee= String.format("%.2f", caloriee);

                                String pass= String.valueOf(formattedcaloriee);

                                Intent intent = new Intent(Calorie_intake_calculation.this, Calorie_intake_result.class);
                                intent.putExtra("message_key",pass);
                                startActivity(intent);
                            }else {
                                edid1.setError("Invalid");
                                edid2.setError("Invalid");
                                edid3.setError("Invalid");
                                edid4.setError("Invalid");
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
        edid3.setText("");
        edid4.setText("");

        // Clear the EditText input
    }

}