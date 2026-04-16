package com.example.medi_app;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find the progress bar by its ID
        CircularProgressBar circularProgressBar = findViewById(R.id.circularProgressBar);

        // Set its maximum value (Total Doses for the day)
        circularProgressBar.setProgressMax(100f);

        // Animate it to the current taken amount
        circularProgressBar.setProgressWithAnimation(66f, 2000L);

        // ---> 1. WE CALL THE METHOD HERE SO IT ACTUALLY RUNS <---
        testServerConnection();
    }

    // ---> 2. THE METHOD IS NOW SAFELY INSIDE THE CLASS BOUNDARIES <---
    private void testServerConnection() {
        ApiService apiService = RetrofitClient.getApiService();

        apiService.pingServer().enqueue(new Callback<Object>() {
            @Override
            public void onResponse(Call<Object> call, Response<Object> response) {
                if (response.isSuccessful()) {
                    Log.d("MediBuddy", "SUCCESS: Connected to Node.js backend!");
                } else {
                    Log.e("MediBuddy", "Connected, but got an error: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Object> call, Throwable t) {
                Log.e("MediBuddy", "FAILED: Could not reach the server. " + t.getMessage());
            }
        });
    }
} // <--- THIS IS THE TRUE END OF THE CLASS