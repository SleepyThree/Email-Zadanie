package com.example.zadanieemail;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText Email;
    private EditText Password;
    private EditText PowtorzPassword;
    private Button SprawdzBtn;
    private TextView Wynik;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Email = findViewById(R.id.email);
        Password = findViewById(R.id.Password);
        PowtorzPassword = findViewById(R.id.PasswordPowtorzony);
        SprawdzBtn = findViewById(R.id.SprawdzBtn);
        Wynik = findViewById(R.id.Wynik);

        SprawdzBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String PodanyEmail = Email.getText().toString();
                String Haslo = Password.getText().toString();
                String PowHaslo = PowtorzPassword.getText().toString();
                if (PodanyEmail.contains("@") && !Haslo.isEmpty()  && PowHaslo.equals(Haslo)){
                    Wynik.setText("Witaj " + PodanyEmail);
                }else if(!PodanyEmail.contains("@")){
                    Wynik.setText("Błędny email");
                } else if (Haslo.isEmpty()) {
                    Wynik.setText("Błędne hasło");
                } else if (!PowHaslo.equals(Haslo)) {
                    Wynik.setText("Powtórzone hasło różni sie od podanego");
                }else{
                    Wynik.setText("Dane są błędne");
                }
            }
        });





    }
    }