package com.example.translstaff;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class YourReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {

        System.exit(0);
    }
}
