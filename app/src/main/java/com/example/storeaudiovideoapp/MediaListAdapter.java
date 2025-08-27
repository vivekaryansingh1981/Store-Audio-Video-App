package com.example.storeaudiovideoapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MediaListAdapter extends RecyclerView.Adapter<MediaListAdapter.VH> {
    private List<MediaModel> items;
    private Context ctx;

    public MediaListAdapter(Context c, List<MediaModel> items) {
        this.items = items; this.ctx = c;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_media, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        MediaModel m = items.get(position);
        holder.tvName.setText(m.getName());
        holder.tvType.setText(m.getType());
        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(ctx, PlayerActivity.class);
            i.putExtra("path", m.getPath());
            i.putExtra("type", m.getType());
            ctx.startActivity(i);
        });
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvType;
        VH(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvType = itemView.findViewById(R.id.tvType);
        }
    }
}
