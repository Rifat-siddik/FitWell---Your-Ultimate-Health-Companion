package com.fitnesscalc.fitwell;

import static androidx.fragment.app.FragmentManager.TAG;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    CardView bmi,bmr,Ideal_body_weight,water_intake,protine_intake,calories_intake;
           LinearLayout waterh,Juice_drinking,fruits,vegetable,meat,fish;
    DrawerLayout drawer_layout;
    MaterialToolbar materialtoolbar;
    NavigationView navigation_view;
    private InterstitialAd mInterstitialAd;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bmi=findViewById(R.id.bmi);
        bmr=findViewById(R.id.bmr);
        Ideal_body_weight=findViewById(R.id.Ideal_body_weight);
        water_intake=findViewById(R.id.water_intake);
        protine_intake=findViewById(R.id.protine_intake);
        calories_intake=findViewById(R.id.calories_intake);
        waterh=findViewById(R.id.waterh);
        Juice_drinking=findViewById(R.id.Juice_drinking);
        fruits=findViewById(R.id.fruits);
        vegetable=findViewById(R.id.vegetable);
        meat=findViewById(R.id.meat);
        fish=findViewById(R.id.fish);

        drawer_layout=findViewById(R.id.drawer_layout);
        materialtoolbar=findViewById(R.id.materialtoolbar);
        navigation_view=findViewById(R.id.navigation_view);




        new Thread(
                () -> {
                    // Initialize the Google Mobile Ads SDK on a background thread.
                    MobileAds.initialize(this, initializationStatus -> {});
                })
                .start();

        fullscreenads();


//--------------------------------------------------------------------------------------------------
ActionBarDrawerToggle actionBarDrawerToggle=new ActionBarDrawerToggle(
        MainActivity.this,drawer_layout,materialtoolbar,R.string.Drawer_closed,R.string.Drawer_open
);
drawer_layout.addDrawerListener(actionBarDrawerToggle);
navigation_view.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
        if(menuItem.getItemId()==R.id.privacy){
           Intent intent=new Intent(MainActivity.this,Privacy_policy.class);
           startActivity(intent);

        }

        return false;
    }
});




//--------------------------------------------------------------------------------------------------
        bmi.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent intent=new Intent(MainActivity.this,bmi_calculation.class);
        startActivity(intent);
    }
});
//--------------------------------------------------------------------------------------------------
        bmr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this,bmr_calculation.class);
                startActivity(intent);
            }
        });
//--------------------------------------------------------------------------------------------------
        Ideal_body_weight.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent intent=new Intent(MainActivity.this,Ideal_body_weight.class);
        startActivity(intent);
    }
});
//--------------------------------------------------------------------------------------------------
        water_intake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this,Water_intake_calculation.class);
                startActivity(intent);
            }
        });
//--------------------------------------------------------------------------------------------------
        protine_intake.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent intent=new Intent(MainActivity.this,Protien_intake_calculation.class);
        startActivity(intent);
    }
});
//--------------------------------------------------------------------------------------------------
        calories_intake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent=new Intent(MainActivity.this,Calorie_intake_calculation.class);
                startActivity(intent);
            }
        });
//----------------------------------------------------------------------
        //-----------------------------------
        waterh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    Intent intent=new Intent(MainActivity.this,Water_drinking.class);
                    startActivity(intent);
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(MainActivity.this);
                } else {
                    Log.d("TAG", "The interstitial ad wasn't ready yet.");
                }
            }
        });

        Juice_drinking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this,Juice_drinking.class);
                startActivity(intent);
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(MainActivity.this);
                } else {
                    Log.d("TAG", "The interstitial ad wasn't ready yet.");
                }
            }
        });

        fruits.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this,Fruits.class);
                startActivity(intent);
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(MainActivity.this);
                } else {
                    Log.d("TAG", "The interstitial ad wasn't ready yet.");
                }
            }
        });

        vegetable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this,Vegetable.class);
                startActivity(intent);
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(MainActivity.this);
                } else {
                    Log.d("TAG", "The interstitial ad wasn't ready yet.");
                }
            }
        });
        meat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this,Meat.class);
                startActivity(intent);
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(MainActivity.this);
                } else {
                    Log.d("TAG", "The interstitial ad wasn't ready yet.");
                }
            }
        });

        fish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    Intent intent=new Intent(MainActivity.this,Fish.class);
                    startActivity(intent);
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(MainActivity.this);
                } else {
                    Log.d("TAG", "The interstitial ad wasn't ready yet.");
                }
                }
        });
    }
    //----------------------------------------------------------------------------------------------
    private void fullscreenads(){

        AdRequest adRequest = new AdRequest.Builder().build();

        InterstitialAd.load(this,"ca-app-pub-3940256099942544/1033173712", adRequest,
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        // The mInterstitialAd reference will be null until
                        // an ad is loaded.
                        mInterstitialAd = interstitialAd;

                        mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback(){
                            @Override
                            public void onAdClicked() {
                                // Called when a click is recorded for an ad.
                                Log.d(ContentValues.TAG, "Ad was clicked.");
                            }

                            @Override
                            public void onAdDismissedFullScreenContent() {
                                // Called when ad is dismissed.
                                // Set the ad reference to null so you don't show the ad a second time.
                                Log.d(ContentValues.TAG, "Ad dismissed fullscreen content.");
                                mInterstitialAd = null;
                                fullscreenads();
                            }

                            @Override
                            public void onAdFailedToShowFullScreenContent(AdError adError) {
                                // Called when ad fails to show.
                                Log.e(ContentValues.TAG, "Ad failed to show fullscreen content.");
                                mInterstitialAd = null;
                            }

                            @Override
                            public void onAdImpression() {
                                // Called when an impression is recorded for an ad.
                                Log.d(ContentValues.TAG, "Ad recorded an impression.");
                            }

                            @Override
                            public void onAdShowedFullScreenContent() {
                                // Called when ad is shown.
                                Log.d(ContentValues.TAG, "Ad showed fullscreen content.");
                            }
                        });
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        // Handle the error
                        mInterstitialAd = null;
                    }
                });


    }
}