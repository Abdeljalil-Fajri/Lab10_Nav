package com.example.navigationdrawerdemo;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import androidx.fragment.app.ListFragment;

public class CoursesFragment extends ListFragment {

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        String[] courses = {
                "Mobile Programming",
                "Database Systems",
                "Algorithms and Data Structures",
                "Operating Systems",
                "Software Engineering",
                "Computer Networks",
                "Artificial Intelligence",
                "Web Development"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                getActivity(),
                android.R.layout.simple_list_item_1,
                courses
        );
        setListAdapter(adapter);
    }
}