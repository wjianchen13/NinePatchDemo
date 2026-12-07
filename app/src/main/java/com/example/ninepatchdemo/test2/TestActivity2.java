package com.example.ninepatchdemo.test2;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ninepatchdemo.R;

/**
 * 列表加载远程的.9图片
 */
public class TestActivity2 extends AppCompatActivity {

    /**
     * 测试使用的远程原始 .9 图片。
     */
    private String mUrl = "https://timg.shahlalive.com/upload/message_bubble/animation/2026-11-20/88af45b288d399933ef8ace703e1c8eb.png";

    /**
     * 初始化测试页面。
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_test2);
        RecyclerView recyclerView = findViewById(R.id.recycler_bubbles); // 获取测试列表
        recyclerView.setLayoutManager(new LinearLayoutManager(this)); // 使用纵向列表展示消息
        recyclerView.setAdapter(new BubbleTestAdapter(mUrl)); // 添加 20 条共用气泡 URL 的测试消息


    }

    /**
     * 使用同一个消息标识加载普通公屏气泡。
     */
    public void onTest1(View v) {

    }

    /**
     * 使用同一条消息加载键盘公屏气泡，验证两个区域的内存资源隔离。
     */
    public void onTestKeyboard(View v) {

    }

    /**
     * 释放 View 上的请求，再点击加载可观察内存缓存是否命中。
     */
    public void onClearBubble(View v) {

    }

    /**
     * 页面销毁时释放与测试 View 关联的请求。
     */
    @Override
    protected void onDestroy() {

        super.onDestroy();
    }


}