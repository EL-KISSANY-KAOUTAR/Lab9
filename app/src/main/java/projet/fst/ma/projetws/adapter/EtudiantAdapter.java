package projet.fst.ma.projetws.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import projet.fst.ma.projetws.R;
import projet.fst.ma.projetws.beans.Etudiant;

public class EtudiantAdapter extends RecyclerView.Adapter<EtudiantAdapter.EtudiantViewHolder> {

    private List<Etudiant> etudiantsssss;
    private Context contextooo;
    private OnItemClickListener listenerrro;

    public interface OnItemClickListener {
        void onItemClick(Etudiant etudiant);
    }

    public EtudiantAdapter(Context context, List<Etudiant> etudiants, OnItemClickListener listener) {
        this.contextooo  = context;
        this.etudiantsssss = etudiants;
        this.listenerrro  = listener;
    }

    @NonNull
    @Override
    public EtudiantViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(contextooo).inflate(R.layout.item_etudiant, parent, false);
        return new EtudiantViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EtudiantViewHolder holder, int position) {
        Etudiant eTu = etudiantsssss.get(position);

        // Initiales dans l'avatar
        String initiales = "";
        if (eTu.getNom() != null && !eTu.getNom().isEmpty())
            initiales += eTu.getNom().substring(0, 1).toUpperCase();
        if (eTu.getPrenom() != null && !eTu.getPrenom().isEmpty())
            initiales += eTu.getPrenom().substring(0, 1).toUpperCase();
        holder.avatarrro.setText(initiales);

        // Nom complettttt
        holder.NomPrenom.setText(eTu.getNom() + " " + eTu.getPrenom());

        //  Ville
        holder.Villeee.setText("📍 " + eTu.getVille());

        // Sexe
        String sexe = eTu.getSexe() != null ? eTu.getSexe().toLowerCase().trim() : "";
        if (sexe.equals("femme") || sexe.equals("f")) {
            holder.Sexe.setText("👩 Femme");
            holder.Sexe.setBackgroundColor(0x1AFF69B4); // rose transparent
            holder.Sexe.setTextColor(0xFFFF69B4);
        } else {
            holder.Sexe.setText("👨 Homme");
            holder.Sexe.setBackgroundColor(0x1A6C63FF); // violet transparent
            holder.Sexe.setTextColor(0xFF9C8FFF);
        }

        // Cliccc sur le bouton menuuuu
        holder.boutonMenu.setOnClickListener(v -> {
            if (listenerrro != null) listenerrro.onItemClick(eTu);
        });

        // Clicccc sur toute la ligne aussiiiii
        holder.itemView.setOnClickListener(v -> {
            if (listenerrro != null) listenerrro.onItemClick(eTu);
        });
    }

    @Override
    public int getItemCount() {
        return etudiantsssss != null ? etudiantsssss.size() : 0;
    }

    public void updateList(List<Etudiant> newList) {
        this.etudiantsssss = newList;
        notifyDataSetChanged();
    }

    public static class EtudiantViewHolder extends RecyclerView.ViewHolder {
        TextView avatarrro, NomPrenom, Villeee, Sexe, boutonMenu;

        public EtudiantViewHolder(@NonNull View itemView) {
            super(itemView);
            avatarrro   = itemView.findViewById(R.id.avatar);
            NomPrenom   = itemView.findViewById(R.id.tvNomPrenom);
            Villeee     = itemView.findViewById(R.id.tvVille);
            Sexe        = itemView.findViewById(R.id.tvSexe);
            boutonMenu     = itemView.findViewById(R.id.btnMenu);
        }
    }
}