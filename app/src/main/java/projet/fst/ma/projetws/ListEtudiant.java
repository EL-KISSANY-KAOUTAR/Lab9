package projet.fst.ma.projetws;

import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import projet.fst.ma.projetws.adapter.EtudiantAdapter;
import projet.fst.ma.projetws.beans.Etudiant;

public class ListEtudiant extends AppCompatActivity {

    private RecyclerView recyclerViewwwer;
    private EtudiantAdapter adapterrr;
    private List<Etudiant> etudiantListtt = new ArrayList<>();
    private RequestQueue requestQueueeee;
    private SwipeRefreshLayout swipeRefreshLayouttt;
    private View btnBackkk;

    private static final String loadddUrl = "http://10.0.2.2/projet/ws/loadEtudiant.php";
    private static final String deleteeeUrl = "http://10.0.2.2/projet/ws/deleteEtudiant.php";
    private static final String updateeeUrl = "http://10.0.2.2/projet/ws/updateEtudiant.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_etudiant);

        recyclerViewwwer = findViewById(R.id.recyclerView);
        swipeRefreshLayouttt = findViewById(R.id.swipeRefresh);
        btnBackkk = findViewById(R.id.btnBack);

        recyclerViewwwer.setLayoutManager(new LinearLayoutManager(this));
        adapterrr = new EtudiantAdapter(this, etudiantListtt, this::showActionDialog);
        recyclerViewwwer.setAdapter(adapterrr);

        requestQueueeee = Volley.newRequestQueue(this);

        loadEtudiants();

        swipeRefreshLayouttt.setOnRefreshListener(this::loadEtudiants);

        // Action du bouton retour
        if (btnBackkk != null) {
            btnBackkk.setOnClickListener(v -> finish());
        }
    }

    private void loadEtudiants() {
        swipeRefreshLayouttt.setRefreshing(true);
        StringRequest request = new StringRequest(Request.Method.POST, loadddUrl,
                response -> {
                    Log.d("JSON_RESPONSE", "Données reçues : " + response);
                    try {
                        Type type = new TypeToken<Collection<Etudiant>>(){}.getType();
                        Collection<Etudiant> etudiants = new Gson().fromJson(response, type);
                        etudiantListtt.clear();
                        if (etudiants != null) {
                            etudiantListtt.addAll(etudiants);
                        }
                        adapterrr.updateList(etudiantListtt);
                    } catch (Exception e) {
                        Log.e("GSON", "Erreur parsing JSON: " + e.getMessage());
                    }
                    swipeRefreshLayouttt.setRefreshing(false);
                },
                error -> {
                    Log.e("VOLLEY", "Erreur chargement: " + error.getMessage());
                    swipeRefreshLayouttt.setRefreshing(false);
                });
        requestQueueeee.add(request);
    }

    private void showActionDialog(Etudiant etudiant) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_actions, null);
        bottomSheetDialog.setContentView(view);

        TextView title = view.findViewById(R.id.tvActionTitle);
        View btnEdit = view.findViewById(R.id.btnEdit);
        View btnDelete = view.findViewById(R.id.btnDelete);

        title.setText("Options pour " + etudiant.getNom() + " " + etudiant.getPrenom());

        btnEdit.setOnClickListener(v -> {
            bottomSheetDialog.dismiss();
            showUpdateDialog(etudiant);
        });

        btnDelete.setOnClickListener(v -> {
            bottomSheetDialog.dismiss();
            showDeleteConfirmation(etudiant);
        });

        bottomSheetDialog.show();
    }

    private void showUpdateDialog(Etudiant etudiant) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.activity_add_etudiant, null);
        builder.setView(view);

        TextView titleee = view.findViewById(R.id.title);
        EditText nommm = view.findViewById(R.id.nom);
        EditText prenommm = view.findViewById(R.id.prenom);
        Spinner villeeee = view.findViewById(R.id.ville);
        RadioButton k = view.findViewById(R.id.m);
        RadioButton v = view.findViewById(R.id.f);
        Button aaadd = view.findViewById(R.id.add);
        Button boutnCancel = view.findViewById(R.id.btn_cancel);

        titleee.setText("Modifier l'Étudiant");
        nommm.setText(etudiant.getNom());
        prenommm.setText(etudiant.getPrenom());
        aaadd.setText("Enregistrer les modifications");

        for (int i = 0; i < villeeee.getCount(); i++) {
            if (villeeee.getItemAtPosition(i).toString().equalsIgnoreCase(etudiant.getVille())) {
                villeeee.setSelection(i);
                break;
            }
        }

        if (etudiant.getSexe() != null && etudiant.getSexe().equalsIgnoreCase("femme")) {
            v.setChecked(true);
        } else {
            k.setChecked(true);
        }

        AlertDialog dialog = builder.create();

        aaadd.setOnClickListener(vieww -> {
            String sexe = k.isChecked() ? "homme" : "femme";
            updateEtudiant(etudiant.getId(),
                    nommm.getText().toString().trim(),
                    prenommm.getText().toString().trim(),
                    villeeee.getSelectedItem().toString(),
                    sexe);
            dialog.dismiss();
        });

        boutnCancel.setOnClickListener(vieww -> dialog.dismiss());

        dialog.show();
    }

    private void updateEtudiant(int id, String n, String p, String v, String s) {
        StringRequest request = new StringRequest(Request.Method.POST, updateeeUrl,
                response -> {
                    Toast.makeText(ListEtudiant.this, "Modification réussie", Toast.LENGTH_SHORT).show();
                    loadEtudiants();
                },
                error -> {
                    Log.e("DEBUG_UPDATE", "Erreur Volley : " + error.getMessage());
                    Toast.makeText(this, "Erreur de connexion", Toast.LENGTH_SHORT).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id", String.valueOf(id));
                params.put("nom", n);
                params.put("prenom", p);
                params.put("ville", v);
                params.put("sexe", s);
                return params;
            }
        };
        requestQueueeee.add(request);
    }

    private void showDeleteConfirmation(Etudiant etudiant) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_delete_confirm, null);
        builder.setView(view);

        TextView tvTitle = view.findViewById(R.id.tvConfirmTitle);
        TextView tvMessage = view.findViewById(R.id.tvConfirmMessage);
        Button btnConfirm = view.findViewById(R.id.btnConfirmDelete);
        Button btnCancel = view.findViewById(R.id.btnCancelDelete);

        tvTitle.setText("Supprimer " + etudiant.getNom() + " ?");
        tvMessage.setText("Voulez-vous vraiment supprimer l'étudiant " + etudiant.getNom() + " " + etudiant.getPrenom() + " ? Cette action est irréversible.");

        AlertDialog dialog = builder.create();
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        btnConfirm.setOnClickListener(v -> {
            deleteEtudiant(etudiant.getId());
            dialog.dismiss();
        });

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    private void deleteEtudiant(int id) {
        StringRequest request = new StringRequest(Request.Method.POST, deleteeeUrl,
                response -> {
                    Toast.makeText(this, "Étudiant supprimé", Toast.LENGTH_SHORT).show();
                    loadEtudiants();
                },
                error -> Log.e("VOLLEY", "Erreur de suppression: " + error.getMessage())) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id", String.valueOf(id));
                return params;
            }
        };
        requestQueueeee.add(request);
    }
}
