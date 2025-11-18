package com.example.pproject;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    private TextView t1;
    private ProgressBar progressBar;
    private int progressStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        t1 = findViewById(R.id.txt);
        progressBar = findViewById(R.id.pb);
        new ProgressTask().execute();
    }

    private class ProgressTask extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            while (progressStatus < 100) {
                progressStatus += 1;
                SystemClock.sleep(30);
                publishProgress();
            }
            return null;
        }

        @Override
        protected void onProgressUpdate(Void... values) {
            progressBar.setProgress(progressStatus);
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            // Start SignIn activity
            Intent intent = new Intent(MainActivity.this, register.class);
            startActivity(intent);
            finish();
        }
    }
}
