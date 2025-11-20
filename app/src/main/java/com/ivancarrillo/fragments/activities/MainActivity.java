package com.ivancarrillo.fragments.activities;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.fragment.app.FragmentActivity;

import com.ivancarrillo.fragments.R;
import com.ivancarrillo.fragments.fragments.FirstFragment;
import com.ivancarrillo.fragments.fragments.SecondFragment;

public class MainActivity extends FragmentActivity implements FirstFragment.DataListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

    }
    @Override
    public void sendData(String data) {
        SecondFragment secondFragment = (SecondFragment) getSupportFragmentManager().findFragmentById(R.id.fragment_second);
        secondFragment.renderData(data);
    }
}