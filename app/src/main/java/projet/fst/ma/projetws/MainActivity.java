package projet.fst.ma.projetws;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private View boutonAjouterrr, boutonListeee;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        boutonAjouterrr = findViewById(R.id.btnAjout);
        boutonListeee = findViewById(R.id.btnListtttt);

        // Bouton → AddEtudiant
        boutonAjouterrr.setOnClickListener(viewerr -> {
            startActivity(new Intent(this, AddEtudiant.class));
        });

        // Bouton → ListEtudiant
        boutonListeee.setOnClickListener(viewerr -> {
            startActivity(new Intent(this, ListEtudiant.class));
        });
    }
}
