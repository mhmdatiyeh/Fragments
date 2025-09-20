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


public class Fragment1 extends Fragment {

View view;

    public Fragment1() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        view=inflater.inflate(R.layout.fragment_1, container, false);
        Button button1 = view.findViewById(R.id.sendfromfrag1);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText edt1 = view.findViewById(R.id.textfromfrag1);
                Bundle data1 = new Bundle();
                data1.putString("df1", edt1.getText().toString());
                getParentFragmentManager().setFragmentResult("datafromf1",data1);
                edt1.setText("");
            }
        });

        getParentFragmentManager().setFragmentResultListener("datagromf2", this, new FragmentResultListener() {
            @Override
            public void onFragmentResult(@NonNull String requestKey, @NonNull Bundle result) {
                String data = result.getString("df2");
                TextView textView = view.findViewById(R.id.infrag1textview);
                textView.setText(data);
            }
        });

        return view;
    }
}