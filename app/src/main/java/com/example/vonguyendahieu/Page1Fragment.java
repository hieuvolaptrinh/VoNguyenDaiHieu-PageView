package com.example.vonguyendahieu;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.vonguyendahieu.Horizontal.HorizontalMovieAdapter;
import java.util.ArrayList;
import java.util.List;

public class Page1Fragment extends Fragment {

    private RecyclerView recyclerView;
    private HorizontalMovieAdapter adapter;
    private List<Movie> movieList;

    public Page1Fragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_page1, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewHorizontal);

        // Setup horizontal RecyclerView
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext(),
                LinearLayoutManager.HORIZONTAL, false);
        recyclerView.setLayoutManager(layoutManager);

        // Create movie list
        movieList = createMovieList();

        // Set adapter
        adapter = new HorizontalMovieAdapter(movieList);
        recyclerView.setAdapter(adapter);

        return view;
    }

    private List<Movie> createMovieList() {
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("Bố Già", R.drawable.phim1,
                "Phim hài hước về tình cha con", 8.5));
        movies.add(new Movie("Thám Tử Kiện", R.drawable.phim2,
                "Phim hành động kinh dị", 7.8));
        movies.add(new Movie("Người Vợ Cuối Cùng", R.drawable.phim3,
                "Phim tâm lý tình cảm", 8.2));
        movies.add(new Movie("Lạc Trôi", R.drawable.phim4,
                "Phim hoạt hình đầy cảm xúc", 9.1));
        return movies;
    }
}