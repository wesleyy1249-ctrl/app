package com.example.monerominer;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {

    private EditText walletAddressEditText;
    private EditText poolUrlEditText;
    private Button startStopButton;
    private TextView statusTextView;
    private TextView hashrateTextView;

    private final Handler uiUpdateHandler = new Handler(Looper.getMainLooper());
    private final int UI_UPDATE_DELAY = 3000; // 3 seconds

    private final Runnable uiUpdateRunnable = new Runnable() {
        @Override
        public void run() {
            updateUI();
            uiUpdateHandler.postDelayed(this, UI_UPDATE_DELAY);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        walletAddressEditText = findViewById(R.id.wallet_address);
        poolUrlEditText = findViewById(R.id.pool_url);
        startStopButton = findViewById(R.id.start_stop_button);
        statusTextView = findViewById(R.id.status_text);
        hashrateTextView = findViewById(R.id.hashrate_text);

        poolUrlEditText.setText("pool.supportxmr.com:3333");

        startStopButton.setOnClickListener(v -> {
            if (NativeMiner.isRunning()) {
                NativeMiner.stop();
            } else {
                String wallet = walletAddressEditText.getText().toString();
                String pool = poolUrlEditText.getText().toString();
                if (wallet.isEmpty() || pool.isEmpty()) {
                    statusTextView.setText("Status: Endereço ou Pool inválido!");
                    return;
                }
                NativeMiner.start(wallet, pool);
            }
            // The UI will update on the next tick of the handler
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Start UI updates when the app is resumed
        uiUpdateHandler.post(uiUpdateRunnable);
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Stop UI updates when the app is paused to save battery
        uiUpdateHandler.removeCallbacks(uiUpdateRunnable);
    }

    private void updateUI() {
        if (NativeMiner.isRunning()) {
            statusTextView.setText("Status: Minando...");
            hashrateTextView.setText("Hash Rate: " + NativeMiner.getHashRate());
            startStopButton.setText("Parar Mineração");
            walletAddressEditText.setEnabled(false);
            poolUrlEditText.setEnabled(false);
        } else {
            statusTextView.setText("Status: Parado");
            hashrateTextView.setText("Hash Rate: 0 H/s");
            startStopButton.setText("Iniciar Mineração");
            walletAddressEditText.setEnabled(true);
            poolUrlEditText.setEnabled(true);
        }
    }
}
