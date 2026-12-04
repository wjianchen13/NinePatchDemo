package com.example.ninepatchdemo.test1;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ninepatchdemo.R;
import com.example.ninepatchdemo.ninepatch.glide.BubbleNinePatchGlide;

/**
 * 加载远程的.9图片
 */
public class TestActivity1 extends AppCompatActivity {

    /**
     * 显示远程气泡的文字控件。
     */
    private TextView tvTest;

    /**
     * 测试使用的远程原始 .9 图片。
     */
    private String mUrl = "https://timg.shahlalive.com/upload/message_bubble/animation/2026-11-20/88af45b288d399933ef8ace703e1c8eb.png";

    /**
     * 测试消息对象，其标识在重新绑定时保持不变。
     */
    private final ChatMessage message = new ChatMessage("demo-message-1", mUrl);

    /**
     * 初始化测试页面。
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_test1);
        tvTest = findViewById(R.id.tv_test);

    }

    /**
     * 使用同一个消息标识加载普通公屏气泡。
     */
    public void onTest1(View v) {
        BubbleNinePatchGlide.load(tvTest, message.url, message.id, BubbleNinePatchGlide.ChatArea.NORMAL); // 反复点击可观察相同标识的缓存复用
    }

    /**
     * 使用同一条消息加载键盘公屏气泡，验证两个区域的内存资源隔离。
     */
    public void onTestKeyboard(View v) {
        BubbleNinePatchGlide.load(tvTest, message.url, message.id, BubbleNinePatchGlide.ChatArea.KEYBOARD); // URL 相同，但聊天区域不同
    }

    /**
     * 释放 View 上的请求，再点击加载可观察内存缓存是否命中。
     */
    public void onClearBubble(View v) {
        BubbleNinePatchGlide.clear(tvTest); // 清除 View 引用，空闲资源可进入 Glide 内存缓存
    }

    /**
     * 页面销毁时释放与测试 View 关联的请求。
     */
    @Override
    protected void onDestroy() {
        BubbleNinePatchGlide.clear(tvTest); // 不在页面销毁后保留气泡请求
        super.onDestroy();
    }

    /**
     * 表示一条带稳定标识的测试消息。
     */
    private static final class ChatMessage {
        /**
         * 消息稳定标识，区分不同消息的内存资源。
         */
        private final String id;

        /**
         * 消息使用的气泡源文件地址。
         */
        private final String url;

        /**
         * 创建测试消息，重新绑定时沿用同一个标识。
         */
        private ChatMessage(String id, String url) {
            this.id = id; // 保存消息标识
            this.url = url; // 保存气泡 URL
        }
    }

}