package com.example.trabajopractico2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;

public class LlamadaBroadcastReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Toast.makeText(context,"Pantalla desbloqueada detectada.", Toast.LENGTH_LONG).show();
        Log.d("Llamada", "onReceive: Pantalla desbloqueada");
        Intent i = new Intent(Intent.ACTION_CALL, Uri.parse("tel:2657585803"));
        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(i);
    }
}
