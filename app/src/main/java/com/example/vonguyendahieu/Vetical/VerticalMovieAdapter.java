package com.example.vonguyendahieu.Vetical;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vonguyendahieu.Movie;
import com.example.vonguyendahieu.R;
import java.util.List;

public class VerticalMovieAdapter extends RecyclerView.Adapter<VerticalMovieAdapter.MovieViewHolder> {
    private List<Movie> movieList;

    public VerticalMovieAdapter(List<Movie> movieList) {
        this.movieList = movieList;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_movie_vertical, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);
        holder.imageView.setImageResource(movie.getImageResource());
        holder.titleView.setText(movie.getTitle());
        holder.descriptionView.setText(movie.getDescription());
        holder.ratingView.setText(String.format("⭐ %.1f", movie.getRating()));
    }

    @Override
    public int getItemCount() {
        return movieList.size();
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView titleView;
        TextView descriptionView;
        TextView ratingView;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.movieImage);
            titleView = itemView.findViewById(R.id.movieTitle);
            descriptionView = itemView.findViewById(R.id.movieDescription);
            ratingView = itemView.findViewById(R.id.movieRating);
        }
    }
}

