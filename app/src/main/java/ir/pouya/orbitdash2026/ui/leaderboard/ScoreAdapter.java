package ir.pouya.orbitdash2026.ui.leaderboard;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textview.MaterialTextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import ir.pouya.orbitdash2026.R;
import ir.pouya.orbitdash2026.data.db.ScoreItem;

public class ScoreAdapter extends RecyclerView.Adapter<ScoreAdapter.VH> {

    private final List<ScoreItem> items;
    private final SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US);

    public ScoreAdapter(List<ScoreItem> items) {
        this.items = items;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_score, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        ScoreItem e = items.get(pos);
        h.tvRank.setText("#" + (pos + 1));
        h.tvScore.setText(String.valueOf(e.score));
        h.tvMeta.setText("Time " + e.durationSec + "s • " + fmt.format(new Date(e.createdAt)));
    }

    @Override public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        MaterialTextView tvRank, tvScore, tvMeta;
        VH(@NonNull View itemView) {
            super(itemView);
            tvRank = itemView.findViewById(R.id.tvRank);
            tvScore = itemView.findViewById(R.id.tvScore);
            tvMeta = itemView.findViewById(R.id.tvMeta);
        }
    }
}