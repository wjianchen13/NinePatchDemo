package com.example.ninepatchdemo.test1;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ninepatchdemo.R;

/**
 * 加载远程的.9图片
 */
public class TestActivity1 extends AppCompatActivity {

    private TextView tvTest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_test1);
        tvTest = findViewById(R.id.tv_test);

    }

    public void onTest1(View v) {

    }

}