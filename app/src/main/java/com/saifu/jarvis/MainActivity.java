package com.saifu.jarvis;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.view.Gravity;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        Button button = new Button(this);
        button.setText("Bolo");
        button.setTextSize(32);
        button.setGravity(Gravity.CENTER);
        button.setOnClickListener(v -> listen());
        setContentView(button);
    }

    private void listen() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        try {
            startActivityForResult(intent, 1);
        } catch (Exception e) {
            Toast.makeText(this, "Voice input nahi mila", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request != 1 || result != RESULT_OK || data == null) return;
        String said = data.getStringArrayListExtra(
                RecognizerIntent.EXTRA_RESULTS).get(0);
        String url = "https://www.youtube.com/results?search_query="
                + Uri.encode(said);
        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
    }
}
