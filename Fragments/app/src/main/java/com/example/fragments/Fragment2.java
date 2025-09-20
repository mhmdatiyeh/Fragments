package com.example.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentResultListener;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;


public class Fragment2 extends Fragment {

    View view;


    public Fragment2() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        view=inflater.inflate(R.layout.fragment_2, container, false);
        Button button2 = view.findViewById(R.id.sendfromfrag2);
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText edt2 = view.findViewById(R.id.textfromfrag2);
                Bundle data1 = new Bundle();
                data1.putString("df2", edt2.getText().toString());
                getParentFragmentManager().setFragmentResult("datafromf2",data1);
                edt2.setText("");
            }
        });
        getParentFragmentManager().setFragmentResultListener("datafromf1", this, new FragmentResultListener() {
            @Override
            public void onFragmentResult(@NonNull String requestKey, @NonNull Bundle result) {
                String data = result.getString("df1");
                TextView textView = view.findViewById(R.id.infrag2textview);
                textView.setText(data);
            }
        });

        return view;
    }
}