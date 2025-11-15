package com.example.vonguyendahieu;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.vonguyendahieu.Grid.GridMovieAdapter;
import java.util.ArrayList;
import java.util.List;

public class Page3Fragment extends Fragment {

    private RecyclerView recyclerView;
    private GridMovieAdapter adapter;
    private List<Movie> movieList;

    public Page3Fragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_page3, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewGrid);

        // Setup grid RecyclerView with 2 columns
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        recyclerView.setLayoutManager(gridLayoutManager);

        // Create movie list
        movieList = createMovieList();

        // Set adapter
        adapter = new GridMovieAdapter(movieList);
        recyclerView.setAdapter(adapter);

        return view;
    }

    private List<Movie> createMovieList() {
        List<Movie> movies = new ArrayList<>();
        // Add multiple movies for grid view
        movies.add(new Movie("Bố Già", R.drawable.phim1, "Hài hước gia đình", 8.5));
        movies.add(new Movie("Thám Tử Kiện", R.drawable.phim2, "Trinh thám kinh dị", 7.8));
        movies.add(new Movie("Người Vợ Cuối Cùng", R.drawable.phim3, "Tâm lý tình cảm", 8.2));
        movies.add(new Movie("Lạc Trôi", R.drawable.phim4, "Hoạt hình phiêu lưu", 9.1));
        movies.add(new Movie("Bố Già", R.drawable.phim1, "Hài hước gia đình", 8.5));
        movies.add(new Movie("Thám Tử Kiện", R.drawable.phim2, "Trinh thám kinh dị", 7.8));
        movies.add(new Movie("Người Vợ Cuối Cùng", R.drawable.phim3, "Tâm lý tình cảm", 8.2));
        movies.add(new Movie("Lạc Trôi", R.drawable.phim4, "Hoạt hình phiêu lưu", 9.1));
        return movies;
    }
}