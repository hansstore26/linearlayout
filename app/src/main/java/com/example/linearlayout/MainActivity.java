package com.example.linearlayout;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText kodePesantren, nis, password;
    Button btnMasuk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        kodePesantren = findViewById(R.id.kodePesantren);
        nis = findViewById(R.id.nis);
        password = findViewById(R.id.password);
        btnMasuk = findViewById(R.id.btnMasuk);

        btnMasuk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String kode = kodePesantren.getText().toString();
                String nomor = nis.getText().toString();
                String pass = password.getText().toString();

                if(kode.isEmpty() || nomor.isEmpty() || pass.isEmpty()){
                    Toast.makeText(MainActivity.this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Login berhasil (dummy)", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}