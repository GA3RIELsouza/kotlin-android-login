package br.com.primeirasenha

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.core.content.ContextCompat
import android.util.Log

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val mensagem = findViewById<TextView>(R.id.mensagem);
        mensagem.text = "";

        val TAG = "AulaLog";

        val email = findViewById<EditText>(R.id.email);
        val password = findViewById<EditText>(R.id.password);

        val botao = findViewById<Button>(R.id.button);

        botao.setOnClickListener {
            when {
                email.text.toString().isBlank() -> {
                    Log.d(TAG, "E-mail missing.");

                    mensagem.text = "Informe o e-mail!";
                    mensagem.setTextColor(ContextCompat.getColor(this, R.color.purple_200));
                }

                password.text.toString().isBlank() -> {
                    Log.d(TAG, "Password missing.");

                    mensagem.text = "Informe a senha!";
                    mensagem.setTextColor(ContextCompat.getColor(this, R.color.purple_200));
                }

                else -> {
                    Log.d(TAG, "Logged in successfully!\nE-mail: ${email.text}\nPassword: ${password.text}");

                    mensagem.text = "Preenchido!";
                    mensagem.setTextColor(ContextCompat.getColor(this, R.color.teal_200));
                }
            }
        }
    }
}