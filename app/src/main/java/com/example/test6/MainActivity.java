package com.example.test6;

import android.app.AlertDialog;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private CheckBox checkBox;
    private Button button;
    private TextView textViewStatus;
    private ConnectivityManager connectivityManager;
    private ConnectivityManager.NetworkCallback networkCallback;
    private boolean isInternetAvailable = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mainactivity);

        checkBox = findViewById(R.id.checkBox);
        button = findViewById(R.id.button);
        textViewStatus = findViewById(R.id.textViewStatus);

        connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);

        setupNetworkCallback();

        // چک اولیه وضعیت
        checkInitialConnection();

        button.setOnClickListener(v -> {
            if (checkBox.isChecked()) {
                showInternetStatusDialog();
            } else {
                Toast.makeText(this, "لطفاً چک‌باکس را فعال کنید!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupNetworkCallback() {
        networkCallback = new ConnectivityManager.NetworkCallback() {
            @Override
            public void onAvailable(@NonNull Network network) {
                super.onAvailable(network);
                runOnUiThread(() -> updateConnectionStatus(true));
            }

            @Override
            public void onLost(@NonNull Network network) {
                super.onLost(network);
                runOnUiThread(() -> updateConnectionStatus(false));
            }

            @Override
            public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
                super.onCapabilitiesChanged(network, networkCapabilities);
                boolean hasInternet = networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                        && networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED);
                runOnUiThread(() -> updateConnectionStatus(hasInternet));
            }
        };

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            connectivityManager.registerDefaultNetworkCallback(networkCallback);
        } else {
            // برای اندروید قدیمی‌تر (خیلی کم استفاده میشه)
            connectivityManager.registerNetworkCallback(
                    new Builder().build(),
                    networkCallback
            );
        }
    }

    private void checkInitialConnection() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null) {
                NetworkCapabilities caps = connectivityManager.getNetworkCapabilities(activeNetwork);
                boolean hasInternet = caps != null &&
                        caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                        caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED);
                updateConnectionStatus(hasInternet);
            } else {
                updateConnectionStatus(false);
            }
        } else {
            updateConnectionStatus(false);
        }
    }

    private void updateConnectionStatus(boolean connected) {
        isInternetAvailable = connected;
        if (connected) {
            textViewStatus.setText("اینترنت وصل است");
            textViewStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            textViewStatus.setText("اینترنت قطع است");
            textViewStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }
    }

    private void showInternetStatusDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("وضعیت اتصال به اینترنت");

        if (isInternetAvailable) {
            builder.setMessage("اینترنت وصل است\nشما آنلاین هستید.");
            builder.setIcon(android.R.drawable.ic_dialog_info);
        } else {
            builder.setMessage("اینترنت قطع است\nلطفاً وای‌فای یا دیتا را روشن کنید.");
            builder.setIcon(android.R.drawable.ic_dialog_alert);
        }

        builder.setPositiveButton("تایید", null);
        builder.show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        try {
            if (connectivityManager != null && networkCallback != null) {
                connectivityManager.unregisterNetworkCallback(networkCallback);
            }
        } catch (Exception e) {
            // ignore
        }
    }

    private class Builder {
        public NetworkRequest build() {
            return null;
        }
    }
}