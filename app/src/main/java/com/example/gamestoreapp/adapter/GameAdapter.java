package com.example.gamestoreapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gamestoreapp.R;
import com.example.gamestoreapp.model.Game;
import java.util.List;

public class GameAdapter extends RecyclerView.Adapter<GameAdapter.GameViewHolder> {

    public interface OnGameClickListener {
        void onGameClick(Game game);
        void onGameDelete(Game game);
    }

    private List<Game> gameList;
    private OnGameClickListener listener;
    private boolean isAdmin;

    public GameAdapter(List<Game> gameList, OnGameClickListener listener, boolean isAdmin) {
        this.gameList = gameList;
        this.listener = listener;
        this.isAdmin = isAdmin;
    }

    @NonNull
    @Override
    public GameViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_game, parent, false);  // Pastikan item_game.xml ada
        return new GameViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GameViewHolder holder, int position) {
        Game game = gameList.get(position);
        holder.bind(game);
    }

    @Override
    public int getItemCount() {
        return gameList.size();
    }

    public void updateList(List<Game> newList) {
        gameList = newList;
        notifyDataSetChanged();
    }

    class GameViewHolder extends RecyclerView.ViewHolder {
        private ImageView ivGameImage;
        private TextView tvGameTitle;
        private TextView tvGameGenre;
        private TextView tvGamePrice;
        private TextView tvGameRating;
        private ImageButton btnEdit;
        private ImageButton btnDelete;
        private View adminButtons;

        GameViewHolder(@NonNull View itemView) {
            super(itemView);
            ivGameImage = itemView.findViewById(R.id.ivGameImage);
            tvGameTitle = itemView.findViewById(R.id.tvGameTitle);
            tvGameGenre = itemView.findViewById(R.id.tvGameGenre);
            tvGamePrice = itemView.findViewById(R.id.tvGamePrice);
            tvGameRating = itemView.findViewById(R.id.tvGameRating);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            adminButtons = itemView.findViewById(R.id.adminButtons);
        }

        void bind(Game game) {
            // Set image placeholder
            ivGameImage.setImageResource(R.drawable.ic_game_placeholder);

            tvGameTitle.setText(game.getTitle());
            tvGameGenre.setText(game.getGenre());
            tvGamePrice.setText(String.format("$%.2f", game.getPrice()));
            tvGameRating.setText(String.format("⭐ %.1f/5.0", game.getRating()));

            // Tampilkan/hilangkan tombol untuk admin
            if (isAdmin) {
                adminButtons.setVisibility(View.VISIBLE);

                btnEdit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        listener.onGameClick(game);
                    }
                });

                btnDelete.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        listener.onGameDelete(game);
                    }
                });
            } else {
                adminButtons.setVisibility(View.GONE);
            }

            // Item click untuk melihat detail
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onGameClick(game);
                }
            });
        }
    }
}