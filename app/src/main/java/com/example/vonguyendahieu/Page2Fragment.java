package com.example.vonguyendahieu;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.vonguyendahieu.Vetical.VerticalMovieAdapter;
import java.util.ArrayList;
import java.util.List;

public class Page2Fragment extends Fragment {

    private RecyclerView recyclerView;
    private VerticalMovieAdapter adapter;
    private List<Movie> movieList;

    public Page2Fragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_page2, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewVertical);

        // Setup vertical RecyclerView
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        recyclerView.setLayoutManager(layoutManager);

        // Create movie list
        movieList = createMovieList();

        // Set adapter
        adapter = new VerticalMovieAdapter(movieList);
        recyclerView.setAdapter(adapter);

        return view;
    }

    private List<Movie> createMovieList() {
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("Bố Già", R.drawable.phim1,
                "Phim hài hước về mối quan hệ cha con đầy cảm động, kể về người cha nghèo nuôi 3 con ăn học. Câu chuyện đầy nước mắt và tiếng cười.", 8.5));
        movies.add(new Movie("Thám Tử Kiện", R.drawable.phim2,
                "Phim trinh thám ly kỳ với nhiều tình tiết bất ngờ. Vụ án bí ẩn không lối thoát sẽ khiến bạn phải căng thẳng đến phút cuối.", 7.8));
        movies.add(new Movie("Người Vợ Cuối Cùng", R.drawable.phim3,
                "Câu chuyện tình yêu đầy bi kịch trong thời loạn lạc. Một người phụ nữ giữa cuộc đời đầy sóng gió và những lựa chọn khó khăn.", 8.2));
        movies.add(new Movie("Lạc Trôi", R.drawable.phim4,
                "Phim hoạt hình đầy cảm xúc về hành trình tìm về nhà của những chú vật cưng đáng yêu. Phù hợp cho cả gia đình.", 9.1));
        return movies;
    }
}