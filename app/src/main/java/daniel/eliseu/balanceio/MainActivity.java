package daniel.eliseu.balanceio;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    EditText edtNome, edtAltura;
    RadioButton rdbFeminino, rdbMasculino;
    Button btnCalcular, btnCalcularNovo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNome = (EditText) findViewById(R.id.edtNome);
        edtAltura = (EditText) findViewById(R.id.edtAltura);
        rdbFeminino = (RadioButton) findViewById(R.id.rdbFeminino);
        rdbMasculino = (RadioButton) findViewById(R.id.rdbMasculino);
        btnCalcular = (Button) findViewById(R.id.btnCalcular);
        btnCalcularNovo = (Button) findViewById(R.id.btnNovo);

        btnCalcularNovo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edtNome.setText("");
                edtAltura.setText("");
                rdbFeminino.setChecked(true);
                edtNome.requestFocus();
            }
        });

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double Altura, pesoIdeal;

                Altura = Float.parseFloat(edtAltura.getText().toString());

                if (rdbFeminino.isChecked()){
                    pesoIdeal = (62.1f*Altura) - 44.7f;
                }else {
                    pesoIdeal = (72.7f*Altura) -58;
                }

                //Exibindo o peso ideal com Toast
                Toast msg = Toast.makeText(getApplicationContext(), "Peso Ideal: " + pesoIdeal, Toast.LENGTH_LONG);
                msg.show();

                //Exibindo o peso ideal com SnakeBar
                Snackbar msg2 = Snackbar.make(v, "Peso Ideal: " + pesoIdeal, 5000);

                msg2.show();

                // Exibindo o peso ideal com um dialog
                AlertDialog.Builder msg3 = new AlertDialog.Builder(MainActivity.this);
                msg3.setTitle("Peso Ideal");
                msg3.setMessage("O seu peso ideal é: " + pesoIdeal);
                msg3.show();
            }
        });
    }
}