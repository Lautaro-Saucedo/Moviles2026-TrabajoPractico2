package com.example.trabajopractico2;
import android.Manifest;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.trabajopractico2.databinding.ActivityMainBinding;
public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding b;
    private LlamadaBroadcastReceiver receiver;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        receiver = new LlamadaBroadcastReceiver();
        b = ActivityMainBinding.inflate(getLayoutInflater());
        super.onCreate(savedInstanceState);
        setContentView(b.getRoot());
        if(chequearPermiso()){
            b.tvPermisos.setVisibility(View.GONE);
        } else {
            b.tvPermisos.setVisibility(View.VISIBLE);
        }
        pedirPermiso();
    }
    private void pedirPermiso(){
        ActivityResultLauncher<String> lanzador = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            permisoConcedido -> {
                if(permisoConcedido){
                    registerReceiver(receiver, new IntentFilter(Intent.ACTION_USER_PRESENT));
                } else {
                    Toast.makeText(MainActivity.this,"Permiso no concedido.",Toast.LENGTH_LONG).show();
                }
            }
        );
        lanzador.launch(Manifest.permission.CALL_PHONE);
    }
    private boolean permisoDenegado(){
        return ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this, Manifest.permission.CALL_PHONE);
    }
    private boolean chequearPermiso(){
        return ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED;
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(receiver);
    }
}
/*
ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED
---^
esto comprueba si el permiso esta, pero no se lo pide, para trabajar con esta linea de codigo
hay que ir a la configuracion de la app en android y darle el permiso manualmente


ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this, Manifest.permission.CALL_PHONE)
---^
chequea si el usuario previamente rechazo el darle permisos a la app,
lo uso para mostrar un textview cuando ya se rechazo el permiso dos veces.
 */