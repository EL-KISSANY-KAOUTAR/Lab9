package projet.fst.ma.projetws;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import projet.fst.ma.projetws.beans.Etudiant;

public class AddEtudiant extends AppCompatActivity implements View.OnClickListener {

    private EditText nommm, prenommm;
    private Spinner villeeee;
    private RadioButton k, v;
    private Button aaadd, boutnCancel;
    private RequestQueue requestQueueeee;

    private static final String insertUrl = "http://10.0.2.2/projet/ws/createEtudiant.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_etudiant);

        nommm = findViewById(R.id.nom);
        prenommm = findViewById(R.id.prenom);
        villeeee = findViewById(R.id.ville);
        k = findViewById(R.id.m);
        v = findViewById(R.id.f);
        aaadd = findViewById(R.id.add);
        boutnCancel = findViewById(R.id.btn_cancel);

        requestQueueeee = Volley.newRequestQueue(this);
        aaadd.setOnClickListener(this);
        boutnCancel.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view == aaadd) {
            envoyerEtudiant();
        } else if (view == boutnCancel) {
            finish(); // Revient à la page précédente
        }
    }

    private void envoyerEtudiant() {
        StringRequest request = new StringRequest(Request.Method.POST, insertUrl,
                response -> {
                    Log.d("RESPONSE", response);
                    Toast.makeText(AddEtudiant.this, "Étudiant ajouté avec succès !", Toast.LENGTH_SHORT).show();
                    
                    // Vider le formulaire
                    viderFormulaire();
                    finish(); // Optionnel : fermer la page après l'ajout réussi
                    
                    try {
                        Type type = new TypeToken<Collection<Etudiant>>(){}.getType();
                        Collection<Etudiant> etudiants = new Gson().fromJson(response, type);
                        for (Etudiant e : etudiants) {
                            Log.d("ETUDIANT", e.toString());
                        }
                    } catch (Exception e) {
                        Log.e("GSON", "Erreur parsing : " + e.getMessage());
                    }
                },
                error -> Log.e("VOLLEY", "Erreur : " + error.getMessage())) {

            @Override
            protected Map<String, String> getParams() {
                String sexe = k.isChecked() ? "homme" : "femme";
                Map<String, String> params = new HashMap<>();
                params.put("nom", nommm.getText().toString());
                params.put("prenom", prenommm.getText().toString());
                params.put("ville", villeeee.getSelectedItem().toString());
                params.put("sexe", sexe);
                return params;
            }
        };
        requestQueueeee.add(request);
    }

    private void viderFormulaire() {
        nommm.setText("");
        prenommm.setText("");
        villeeee.setSelection(0);
        k.setChecked(true); // Remettre par défaut sur Homme
    }
}
